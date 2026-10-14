package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal attestation reservation and its current status. */
public final class SeasonalAttestationReservation {
    private String code;
    private String name;
    private int createdAt;
    private double floorValue;
    private String glAccount;
    private double minimum;
    private int durationMinutes;
    private final double discount;
    private final int expiresAt;
    private final double ratio;
    private SeasonalAttestationReservationStatus status;

    public SeasonalAttestationReservation(
            String code,
            String name,
            int createdAt,
            double floorValue,
            String glAccount,
            double minimum,
            int durationMinutes,
            double discount,
            int expiresAt,
            double ratio,
            SeasonalAttestationReservationStatus status) {
        this.code = code;
        this.name = name;
        this.createdAt = createdAt;
        this.floorValue = floorValue;
        this.glAccount = glAccount;
        this.minimum = minimum;
        this.durationMinutes = durationMinutes;
        this.discount = discount;
        this.expiresAt = expiresAt;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getDiscount() {
        return discount;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public double getRatio() {
        return ratio;
    }

    public SeasonalAttestationReservationStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalAttestationReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalAttestationReservationStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == SeasonalAttestationReservationStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalAttestationReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal attestation reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedVolume() {
        return Math.round(((double) expiresAt - floorValue) * 100.0) / 100.0;
    }

    public SeasonalAttestationReservation copy() {
        return new SeasonalAttestationReservation(
                code,
                name,
                createdAt,
                floorValue,
                glAccount,
                minimum,
                durationMinutes,
                discount,
                expiresAt,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
