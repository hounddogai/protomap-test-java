package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.text.Text;

/** A receipt reservation. Its code is unique within a tenant. */
public final class ReceiptReservation {
    private final String code;
    private final String name;
    private final String phone;
    private final double floorValue;
    private final double margin;
    private final int limit;
    private final double ratio;
    private final double ceiling;
    private ReceiptReservationStatus status;

    public ReceiptReservation(
            String code,
            String name,
            String phone,
            double floorValue,
            double margin,
            int limit,
            double ratio,
            double ceiling,
            ReceiptReservationStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.floorValue = floorValue;
        this.margin = margin;
        this.limit = limit;
        this.ratio = ratio;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getMargin() {
        return margin;
    }

    public int getLimit() {
        return limit;
    }

    public double getRatio() {
        return ratio;
    }

    public double getCeiling() {
        return ceiling;
    }

    public ReceiptReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReceiptReservationStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ReceiptReservationStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ReceiptReservationStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round(floorValue * (double) limit * 100.0) / 100.0;
    }

    public ReceiptReservation copy() {
        return new ReceiptReservation(code, name, phone, floorValue, margin, limit, ratio, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
