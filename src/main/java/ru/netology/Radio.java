package ru.netology;

public class Radio {

    private int numberOfStations = 10;
    private int maxRadioStation = numberOfStations - 1;
    private int maxV = 100;


    public Radio (int number) {
        numberOfStations = number;
        maxRadioStation = numberOfStations - 1;
    }
    public Radio () {}


    private int radioStation;
    private int volumeSound;

    public int getRadioStation() {
        return radioStation;
    }

    public int getVolumeSound() {
        return volumeSound;
    }

    public int getMaxRadioStation() {
        return maxRadioStation;
    }

    public int getToMaxVolume() {
       return maxV;
    }

    public int getToMinVolume() {
        int minV = 0;
        return minV;
    }

    public void setRadioStation(int newRadioStation) {
        if (newRadioStation > maxRadioStation) {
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
        if (station == maxRadioStation) {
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
            newRadioStation = maxRadioStation;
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

 }