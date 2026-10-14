package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.text.Text;

/** A schedule entry. Its code is unique within a tenant. */
public final class ScheduleEntry {
    private final String code;
    private String title;
    private final int durationMinutes;
    private int updatedAt;
    private String externalRef;
    private final double exposure;
    private int createdAt;
    private final double ceiling;
    private final int bookingDate;
    private final int limit;
    private ScheduleEntryStatus status;

    public ScheduleEntry(
            String code,
            String title,
            int durationMinutes,
            int updatedAt,
            String externalRef,
            double exposure,
            int createdAt,
            double ceiling,
            int bookingDate,
            int limit,
            ScheduleEntryStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.updatedAt = updatedAt;
        this.externalRef = externalRef;
        this.exposure = exposure;
        this.createdAt = createdAt;
        this.ceiling = ceiling;
        this.bookingDate = bookingDate;
        this.limit = limit;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getExposure() {
        return exposure;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getLimit() {
        return limit;
    }

    public ScheduleEntryStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleEntryStatus status) {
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

    public boolean canMoveTo(ScheduleEntryStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ScheduleEntryStatus.ACTIVE || next == ScheduleEntryStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == ScheduleEntryStatus.SUSPENDED || next == ScheduleEntryStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == ScheduleEntryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netLoad() {
        return Math.round(((double) durationMinutes + (double) createdAt) * 100.0) / 100.0;
    }

    public ScheduleEntry copy() {
        return new ScheduleEntry(
                code,
                title,
                durationMinutes,
                updatedAt,
                externalRef,
                exposure,
                createdAt,
                ceiling,
                bookingDate,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
