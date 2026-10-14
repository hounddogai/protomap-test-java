package com.acme.finance.revrec.performanceobligation.milestone;

import com.acme.finance.kit.text.Text;

/** One performance obligation snapshot, with what the planners need to act on it. */
public final class PerformanceObligationSnapshot {
    private String code;
    private final String title;
    private double floorValue;
    private String entityCode;
    private int updatedAt;
    private final int limit;
    private int graceDays;
    private final int bookingDate;
    private final double ratio;
    private final int priority;
    private PerformanceObligationSnapshotStatus status;

    public PerformanceObligationSnapshot(
            String code,
            String title,
            double floorValue,
            String entityCode,
            int updatedAt,
            int limit,
            int graceDays,
            int bookingDate,
            double ratio,
            int priority,
            PerformanceObligationSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.entityCode = entityCode;
        this.updatedAt = updatedAt;
        this.limit = limit;
        this.graceDays = graceDays;
        this.bookingDate = bookingDate;
        this.ratio = ratio;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getLimit() {
        return limit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getRatio() {
        return ratio;
    }

    public int getPriority() {
        return priority;
    }

    public PerformanceObligationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PerformanceObligationSnapshotStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PerformanceObligationSnapshotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "performance obligation snapshot", code);
    }

    public double weightedExposure() {
        return Math.round(ratio * (double) priority * 100.0) / 100.0;
    }

    public PerformanceObligationSnapshot copy() {
        return new PerformanceObligationSnapshot(
                code,
                title,
                floorValue,
                entityCode,
                updatedAt,
                limit,
                graceDays,
                bookingDate,
                ratio,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
