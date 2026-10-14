package com.acme.finance.leasing.rightofuse.rollup;

import com.acme.finance.kit.text.Text;

/** A lenient right of use tier as the right of use team keeps it. */
public final class LenientRightOfUseTier {
    private final String code;
    private final String label;
    private final double cost;
    private final int durationMinutes;
    private final String locale;
    private int revision;
    private final String description;
    private final int bookingDate;
    private final String unit;
    private final String timezone;
    private int updatedAt;
    private LenientRightOfUseTierStatus status;

    public LenientRightOfUseTier(
            String code,
            String label,
            double cost,
            int durationMinutes,
            String locale,
            int revision,
            String description,
            int bookingDate,
            String unit,
            String timezone,
            int updatedAt,
            LenientRightOfUseTierStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.durationMinutes = durationMinutes;
        this.locale = locale;
        this.revision = revision;
        this.description = description;
        this.bookingDate = bookingDate;
        this.unit = unit;
        this.timezone = timezone;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getCost() {
        return cost;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getLocale() {
        return locale;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getDescription() {
        return description;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getUnit() {
        return unit;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LenientRightOfUseTierStatus getStatus() {
        return status;
    }

    public void setStatus(LenientRightOfUseTierStatus status) {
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

    public boolean canMoveTo(LenientRightOfUseTierStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LenientRightOfUseTierStatus.DRAINING || next == LenientRightOfUseTierStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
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
                return next == LenientRightOfUseTierStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LenientRightOfUseTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient right of use tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "lenient right of use tier", code);
    }

    public double weightedLoad() {
        return Math.round(((double) durationMinutes + (double) revision) * 100.0) / 100.0;
    }

    public LenientRightOfUseTier copy() {
        return new LenientRightOfUseTier(
                code,
                label,
                cost,
                durationMinutes,
                locale,
                revision,
                description,
                bookingDate,
                unit,
                timezone,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
