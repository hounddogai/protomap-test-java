package com.acme.finance.leasing.remeasurement.window;

import com.acme.finance.kit.text.Text;

/** The record of a capped remeasurement schedule and its current status. */
public final class CappedRemeasurementSchedule {
    private final String code;
    private String title;
    private int version;
    private final int durationMinutes;
    private final int priority;
    private CappedRemeasurementScheduleStatus status;

    public CappedRemeasurementSchedule(
            String code,
            String title,
            int version,
            int durationMinutes,
            int priority,
            CappedRemeasurementScheduleStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.durationMinutes = durationMinutes;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getPriority() {
        return priority;
    }

    public CappedRemeasurementScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(CappedRemeasurementScheduleStatus status) {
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

    public boolean canMoveTo(CappedRemeasurementScheduleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CappedRemeasurementScheduleStatus.DRAINING || next == CappedRemeasurementScheduleStatus.STOPPED;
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
                return next == CappedRemeasurementScheduleStatus.STOPPED;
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

    public void moveTo(CappedRemeasurementScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped remeasurement schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "capped remeasurement schedule", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) version + (double) durationMinutes) * 100.0) / 100.0;
    }

    public CappedRemeasurementSchedule copy() {
        return new CappedRemeasurementSchedule(code, title, version, durationMinutes, priority, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
