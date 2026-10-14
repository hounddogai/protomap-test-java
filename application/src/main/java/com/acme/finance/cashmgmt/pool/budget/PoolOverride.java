package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.text.Text;

/** One pool override, with what the planners need to act on it. */
public final class PoolOverride {
    private final String code;
    private final String label;
    private final int durationMinutes;
    private final int bookingDate;
    private final int capacity;
    private final boolean archived;
    private final String fiscalPeriod;
    private final String category;
    private final double score;
    private final double margin;
    private PoolOverrideStatus status;

    public PoolOverride(
            String code,
            String label,
            int durationMinutes,
            int bookingDate,
            int capacity,
            boolean archived,
            String fiscalPeriod,
            String category,
            double score,
            double margin,
            PoolOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.bookingDate = bookingDate;
        this.capacity = capacity;
        this.archived = archived;
        this.fiscalPeriod = fiscalPeriod;
        this.category = category;
        this.score = score;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCategory() {
        return category;
    }

    public double getScore() {
        return score;
    }

    public double getMargin() {
        return margin;
    }

    public PoolOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PoolOverrideStatus status) {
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

    public boolean canMoveTo(PoolOverrideStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PoolOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveVolume() {
        return Math.round((score - margin) * 100.0) / 100.0;
    }

    public PoolOverride copy() {
        return new PoolOverride(
                code,
                label,
                durationMinutes,
                bookingDate,
                capacity,
                archived,
                fiscalPeriod,
                category,
                score,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
