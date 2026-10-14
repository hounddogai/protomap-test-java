package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.text.Text;

/** A exposure slot. Its code is unique within a tenant. */
public final class ExposureSlot {
    private final String code;
    private final String label;
    private String unit;
    private String costCenter;
    private final boolean pinned;
    private final int bookingDate;
    private final double discount;
    private final String timezone;
    private ExposureSlotStatus status;

    public ExposureSlot(
            String code,
            String label,
            String unit,
            String costCenter,
            boolean pinned,
            int bookingDate,
            double discount,
            String timezone,
            ExposureSlotStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.costCenter = costCenter;
        this.pinned = pinned;
        this.bookingDate = bookingDate;
        this.discount = discount;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getDiscount() {
        return discount;
    }

    public String getTimezone() {
        return timezone;
    }

    public ExposureSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureSlotStatus status) {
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

    public boolean canMoveTo(ExposureSlotStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ExposureSlotStatus.READY || next == ExposureSlotStatus.DRAINING;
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
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ExposureSlotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ExposureSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "exposure slot", code);
    }

    public double effectiveExposure() {
        return Math.round((double) bookingDate * discount * 100.0) / 100.0;
    }

    public ExposureSlot copy() {
        return new ExposureSlot(code, label, unit, costCenter, pinned, bookingDate, discount, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
