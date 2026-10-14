package com.acme.finance.revrec.schedule.item;

import com.acme.finance.kit.text.Text;

/** The record of a schedule item and its current status. */
public final class ScheduleItem {
    private String code;
    private String title;
    private final int batchSize;
    private int tenorDays;
    private final int durationMinutes;
    private ScheduleItemStatus status;

    public ScheduleItem(
            String code,
            String title,
            int batchSize,
            int tenorDays,
            int durationMinutes,
            ScheduleItemStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.tenorDays = tenorDays;
        this.durationMinutes = durationMinutes;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public ScheduleItemStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleItemStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduleItemStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScheduleItemStatus.SCHEDULED || next == ScheduleItemStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ScheduleItemStatus.COMPLETED || next == ScheduleItemStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ScheduleItemStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "schedule item", code);
    }

    public double weightedExposure() {
        return Math.round(((double) tenorDays + (double) durationMinutes) * 100.0) / 100.0;
    }

    public ScheduleItem copy() {
        return new ScheduleItem(code, title, batchSize, tenorDays, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
