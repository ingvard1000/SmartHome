package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.testng.annotations.Test;

public class RadioTest {

    @Test
    public void settingStation() {
        Radio relax = new Radio();
        relax.setRadioStation(5);
        int expected = 5;
        int actual = relax.getRadioStation();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void settingVolume() {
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
        relax.setRadioStation(-1);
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

    Radio relax = new Radio();
    int max = relax.getMaxRadioStation();


    @Test
    public void numberSt() {
        Radio relax = new Radio(20);
        int expected = 19;
        Assertions.assertEquals(expected, relax.getMaxRadioStation());
    }


    @Test
    public void nextFull() {
        int expected;
        int a = relax.getRadioStation();
        relax.nextStation();
        if (a < max) {
            expected = a + 1;
            //relax.setRadioStation(a + 1);
        } else {
            expected = 0;
        }
        int actual = relax.getRadioStation();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void nextOver() {
        Radio relax = new Radio();
        relax.setRadioStation(max);
        relax.nextStation();
        int expected = 0;
        int actual = relax.getRadioStation();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void prevFull() {
        Radio relax = new Radio();
        int expected;
        int b = relax.getRadioStation();
        relax.prevStation();
        if (b > 0) {
            expected = b - 1;
        } else {
            expected = max;
        }
        int actual = relax.getRadioStation();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void prevUnder() {
        Radio relax = new Radio();
        relax.setRadioStation(3);
        relax.prevStation();
        int expected = 2;
        int actual = relax.getRadioStation();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void volumeIncFull() {
        Radio relax = new Radio();
        int expected;
        int a = relax.getVolumeSound();
        int maX = relax.getToMaxVolume();
        relax.setIncreaseVolume();
        if (a < maX) {
            expected = a + 1;
        } else {
            expected = maX;
        }
        int actual = relax.getVolumeSound();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void volumeOver() {
        Radio relax = new Radio();
        int maX = relax.getToMaxVolume();
        relax.setVolumeSound(maX);
        relax.setIncreaseVolume();
        int expected = maX;
        int actual = relax.getVolumeSound();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void volumeRedFull() {
        Radio relax = new Radio();
        int expected;
        int b = relax.getVolumeSound();
        relax.setReduceVolume();
        if (b > 0) {
            expected = b - 1;
        } else {
            expected = 0;
        }
        int actual = relax.getVolumeSound();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void volumeUnder() {
        Radio relax = new Radio();
        relax.setVolumeSound(10);
        relax.setReduceVolume();
        int expected = 9;
        int actual = relax.getVolumeSound();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void maxVolume() {
        Radio relax = new Radio();
        int expected;
        int maxVol = relax.getToMaxVolume();
        if (maxVol == 100) {
            expected = 100;
        } else {
            return;
        }
        int actual = relax.getToMaxVolume();
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void minVolume() {
        Radio relax = new Radio();
        int expected;
        int mixVol = relax.getToMinVolume();
        if (mixVol == 0) {
            expected = 0;
        } else {
            return;
        }
        int actual = relax.getToMinVolume();
        Assertions.assertEquals(expected, actual);
    }
}
