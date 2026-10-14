package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.kit.text.Text;

/** The record of a pending remeasurement rollup and its current status. */
public final class PendingRemeasurementRollup {
    private final String code;
    private final String title;
    private final double rate;
    private final int priority;
    private final String entityCode;
    private final String ownerId;
    private final double margin;
    private final boolean pinned;
    private final int durationMinutes;
    private final String locale;
    private PendingRemeasurementRollupStatus status;

    public PendingRemeasurementRollup(
            String code,
            String title,
            double rate,
            int priority,
            String entityCode,
            String ownerId,
            double margin,
            boolean pinned,
            int durationMinutes,
            String locale,
            PendingRemeasurementRollupStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.priority = priority;
        this.entityCode = entityCode;
        this.ownerId = ownerId;
        this.margin = margin;
        this.pinned = pinned;
        this.durationMinutes = durationMinutes;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public int getPriority() {
        return priority;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getMargin() {
        return margin;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getLocale() {
        return locale;
    }

    public PendingRemeasurementRollupStatus getStatus() {
        return status;
    }

    public void setStatus(PendingRemeasurementRollupStatus status) {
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

    public boolean canMoveTo(PendingRemeasurementRollupStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PendingRemeasurementRollupStatus.READY || next == PendingRemeasurementRollupStatus.DRAINING;
            }
            case WARMING -> {
                return next == PendingRemeasurementRollupStatus.DRAINING;
            }
            case READY -> {
                return next == PendingRemeasurementRollupStatus.DRAINING || next == PendingRemeasurementRollupStatus.STOPPED;
            }
            case DRAINING -> {
                return next == PendingRemeasurementRollupStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PendingRemeasurementRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending remeasurement rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round((margin - (double) priority) * 100.0) / 100.0;
    }

    public PendingRemeasurementRollup copy() {
        return new PendingRemeasurementRollup(
                code,
                title,
                rate,
                priority,
                entityCode,
                ownerId,
                margin,
                pinned,
                durationMinutes,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
