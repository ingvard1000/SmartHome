package ru.netology;

public class Radio {

    public int radioStation = 0;
    public int volumeSound;

    public int getRadioStation() {
        return radioStation;
    }

    public int getVolumeSound() {
        return volumeSound;
    }

    public void setRadioStation(int newRadioStation) {
        if (newRadioStation > 9) {
            return;
        }
        if (newRadioStation < 0) {
            return;
        }
        radioStation = newRadioStation;
    }


    public void nextStation(int newRadioStation) {
        if (newRadioStation > 9) {
            newRadioStation = 0;
        }
        setRadioStation(newRadioStation);
    }

    public void prevStation(int newRadioStation) {
        if (newRadioStation < 0) {
            newRadioStation = 9;
        }
        setRadioStation(newRadioStation);
    }


    public void setVolumeSound(int newVolumeSound) {
        if (newVolumeSound < 0) {
            return;
        }
        if (newVolumeSound > 100) {
            return;
        }
        volumeSound = newVolumeSound;
    }

    public void setIncreaseVolume(int newVolumeSound) {
        if (newVolumeSound < 100) {
            newVolumeSound = volumeSound + 1;
        } else {
            newVolumeSound = 100;
        }
        setVolumeSound(newVolumeSound);
    }

    public void setReduceVolume(int newVolumeSound) {
        if (newVolumeSound > 0) {
           newVolumeSound = volumeSound - 1;
        } else {
            newVolumeSound = 0;
        }
        setVolumeSound(newVolumeSound);
    }

    public int setToMaxVolume() {
        int maxV = 100;
        return maxV;
    }
    public int setToMinVolume() {
        int minV = 0;
        return minV;
    }

}
