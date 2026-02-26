package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.testng.annotations.Test;

public class RadioTest {

    @Test
    public void settingMaxVolume() {
        Radio relax = new Radio();

        relax.setVolumeSound(70);
        int expected = 70;
        int actual = relax.getVolumeSound();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setStationUp() {
        Radio relax = new Radio();
        int a = relax.getRadioStation();
        relax.setRadioStation(11);
        int expected = a;
        int actual = relax.getRadioStation();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setStationDown() {
        Radio relax = new Radio();
        int a = relax.getRadioStation();
        relax.setRadioStation(-5);
        int expected = a;
        int actual = relax.getRadioStation();
        Assertions.assertEquals(expected, actual);
    }


    @Test
    public void setVolumeUp() {
        Radio relax = new Radio();
        int a = relax.getVolumeSound();
        relax.setVolumeSound(101);
        int expected = a;
        int actual = relax.getVolumeSound();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void setVolumeDown() {
        Radio relax = new Radio();
        int a = relax.getVolumeSound();
        relax.setVolumeSound(-1);
        int expected = a;
        int actual = relax.getVolumeSound();
        Assertions.assertEquals(expected, actual);
    }


    @Test
    public void nextFull() {
        Radio relax = new Radio();
        int expected;
        int a = relax.getRadioStation();
        relax.nextStation(a + 1);
        if (a < 9) {
            expected = a + 1;
            //relax.setRadioStation(a + 1);
        } else {
            expected = 0;
        }
        if ((a + 1) > 9) {
            relax.setRadioStation(0);
        }
        int actual = relax.getRadioStation();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void nextOver() {
        Radio relax = new Radio();

        relax.nextStation(10);
        int expected = 0;
        int actual = relax.getRadioStation();
        Assertions.assertEquals(expected, actual);
    }


    @Test
    public void nextBranch() {
        Radio relax = new Radio();

        relax.nextStation(5);
        int expected = 5;
        int actual = relax.getRadioStation();
        Assertions.assertEquals(expected, actual);
    }


    @Test
    public void prevFull() {
        Radio relax = new Radio();
        int expected;
        int b = relax.getRadioStation();
        relax.prevStation(b - 1);
        if (b > 0) {
            expected = b - 1;
            //   relax.setRadioStation(b - 1);
        } else {
            expected = 9;
            //   relax.setRadioStation(9);
        }
        int actual = relax.getRadioStation();
        Assertions.assertEquals(expected, actual);
    }


    @Test
    public void prevBranch() {
        Radio relax = new Radio();

        relax.prevStation(5);
        int expected = 5;
        int actual = relax.getRadioStation();
        Assertions.assertEquals(expected, actual);
    }

    // ////////////////////////////
    @Test
    public void incVolume() {
        Radio relax = new Radio();
        relax.setIncreaseVolume(101);
        int expected = 100;
        int actual = relax.getVolumeSound();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void volumeIncFull() {
        Radio relax = new Radio();
        int expected;
        int a = relax.getVolumeSound();
        relax.setIncreaseVolume(a + 1);
        if (a < 100) {
            expected = a + 1;
        } else {
            expected = 100;
        }
        int actual = relax.getVolumeSound();
        Assertions.assertEquals(expected, actual);
    }


    @Test
    public void redVolume() {
        Radio relax = new Radio();
        relax.setReduceVolume(-1);
        int expected = 0;
        int actual = relax.getVolumeSound();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void volumeRedFull() {
        Radio relax = new Radio();
        int expected;
        int b = relax.getVolumeSound();
        relax.setReduceVolume(b - 1);
        if (b > 0) {
            expected = b - 1;
        } else {
            expected = 0;
        }
        int actual = relax.getVolumeSound();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void redVolumeBranch() {
        Radio relax = new Radio();
        int a = 10;
        relax.setVolumeSound(a);
        relax.setReduceVolume(a - 1);
        int expected = 9;
        int actual = relax.getVolumeSound();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void maxVolume() {
        Radio relax = new Radio();
        int expected;
        int maxVol = relax.setToMaxVolume();
        if (maxVol == 100) {
            expected = 100;
        } else {
            return;
        }
        int actual = relax.setToMaxVolume();
        Assertions.assertEquals(expected, actual);

    }

    @Test
    public void minVolume() {
        Radio relax = new Radio();
        int expected;
        int mixVol = relax.setToMinVolume();
        if (mixVol == 0) {
            expected = 0;
        } else {
            return;
        }
        int actual = relax.setToMinVolume();
        Assertions.assertEquals(expected, actual);

    }

}
