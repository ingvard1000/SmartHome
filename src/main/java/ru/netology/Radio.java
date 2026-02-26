package ru.netology;

public class Radio {

    private int radioStation;
    private int volumeSound;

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


    public void nextStation() {
        int station = getRadioStation();
        int newRadioStation;
        if (station == 9) {
            newRadioStation = 0;
        } else {
            newRadioStation = station + 1;
        }
        setRadioStation(newRadioStation);
    }

    public void prevStation() {
        int station = getRadioStation();
        int newRadioStation;
        if (station == 0) {
            newRadioStation = 9;
        } else {
            newRadioStation = station - 1;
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

    public void setIncreaseVolume() {
        int volume = getVolumeSound();
        int newVolumeSound;
        if (volume == 100) {
            newVolumeSound = 100;
        } else {
            newVolumeSound = volume + 1;
        }
        setVolumeSound(newVolumeSound);
    }

    public void setReduceVolume() {
        int volume = getVolumeSound();
        int newVolumeSound;
        if (volume == 0) {
            newVolumeSound = 0;
        } else {
            newVolumeSound = volume - 1;
        }
        setVolumeSound(newVolumeSound);
    }

    public int getToMaxVolume() {
        int maxV = 100;
        return maxV;
    }

    public int getToMinVolume() {
        int minV = 0;
        return minV;
    }
}