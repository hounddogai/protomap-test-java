package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.text.Text;

/** A sweep reservation. Its code is unique within a tenant. */
public final class SweepReservation {
    private final String code;
    private final String label;
    private final String timezone;
    private final int batchSize;
    private int endsAt;
    private final double ceiling;
    private final String entityCode;
    private SweepReservationStatus status;

    public SweepReservation(
            String code,
            String label,
            String timezone,
            int batchSize,
            int endsAt,
            double ceiling,
            String entityCode,
            SweepReservationStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.batchSize = batchSize;
        this.endsAt = endsAt;
        this.ceiling = ceiling;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public SweepReservationStatus getStatus() {
        return status;
    }

    public void setStatus(SweepReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepReservationStatus next) {
        switch (status) {
            case CREATED -> {
                return next == SweepReservationStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == SweepReservationStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == SweepReservationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(SweepReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netValue() {
        return Math.round((ceiling - (double) batchSize) * 100.0) / 100.0;
    }

    public SweepReservation copy() {
        return new SweepReservation(code, label, timezone, batchSize, endsAt, ceiling, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
