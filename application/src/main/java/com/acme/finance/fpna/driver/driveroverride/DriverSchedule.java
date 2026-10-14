package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.text.Text;

/** The record of a driver schedule and its current status. */
public final class DriverSchedule {
    private final String code;
    private final String label;
    private final int bookingDate;
    private final double weight;
    private final int tenorDays;
    private final String source;
    private int endsAt;
    private final int quantity;
    private final int batchSize;
    private final int attempts;
    private final String ownerId;
    private DriverScheduleStatus status;

    public DriverSchedule(
            String code,
            String label,
            int bookingDate,
            double weight,
            int tenorDays,
            String source,
            int endsAt,
            int quantity,
            int batchSize,
            int attempts,
            String ownerId,
            DriverScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.weight = weight;
        this.tenorDays = tenorDays;
        this.source = source;
        this.endsAt = endsAt;
        this.quantity = quantity;
        this.batchSize = batchSize;
        this.attempts = attempts;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getWeight() {
        return weight;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getSource() {
        return source;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public DriverScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(DriverScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DriverScheduleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == DriverScheduleStatus.DRAINING || next == DriverScheduleStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DriverScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "driver schedule", code);
    }

    public double adjustedLoad() {
        return Math.round(weight * (double) endsAt * 100.0) / 100.0;
    }

    public DriverSchedule copy() {
        return new DriverSchedule(
                code,
                label,
                bookingDate,
                weight,
                tenorDays,
                source,
                endsAt,
                quantity,
                batchSize,
                attempts,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
