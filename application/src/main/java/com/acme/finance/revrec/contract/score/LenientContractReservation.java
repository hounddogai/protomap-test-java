package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.text.Text;

/** The record of a lenient contract reservation and its current status. */
public final class LenientContractReservation {
    private String code;
    private final String name;
    private int endsAt;
    private final double floorValue;
    private double ceiling;
    private int capacity;
    private String locale;
    private final int tenorDays;
    private LenientContractReservationStatus status;

    public LenientContractReservation(
            String code,
            String name,
            int endsAt,
            double floorValue,
            double ceiling,
            int capacity,
            String locale,
            int tenorDays,
            LenientContractReservationStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.floorValue = floorValue;
        this.ceiling = ceiling;
        this.capacity = capacity;
        this.locale = locale;
        this.tenorDays = tenorDays;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public LenientContractReservationStatus getStatus() {
        return status;
    }

    public void setStatus(LenientContractReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientContractReservationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == LenientContractReservationStatus.APPROVED || next == LenientContractReservationStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == LenientContractReservationStatus.REJECTED || next == LenientContractReservationStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == LenientContractReservationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LenientContractReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient contract reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "lenient contract reservation", code);
    }

    public double effectiveExposure() {
        return Math.round(ceiling * floorValue * 100.0) / 100.0;
    }

    public LenientContractReservation copy() {
        return new LenientContractReservation(
                code,
                name,
                endsAt,
                floorValue,
                ceiling,
                capacity,
                locale,
                tenorDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
