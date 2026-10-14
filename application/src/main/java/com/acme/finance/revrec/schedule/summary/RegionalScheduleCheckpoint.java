package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.text.Text;

/** A regional schedule checkpoint as the schedule team keeps it. */
public final class RegionalScheduleCheckpoint {
    private final String code;
    private final String title;
    private final int bookingDate;
    private final String segment;
    private final String notes;
    private final int batchSize;
    private int updatedAt;
    private final double budget;
    private RegionalScheduleCheckpointStatus status;

    public RegionalScheduleCheckpoint(
            String code,
            String title,
            int bookingDate,
            String segment,
            String notes,
            int batchSize,
            int updatedAt,
            double budget,
            RegionalScheduleCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.segment = segment;
        this.notes = notes;
        this.batchSize = batchSize;
        this.updatedAt = updatedAt;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getSegment() {
        return segment;
    }

    public String getNotes() {
        return notes;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getBudget() {
        return budget;
    }

    public RegionalScheduleCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalScheduleCheckpointStatus status) {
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

    public boolean canMoveTo(RegionalScheduleCheckpointStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == RegionalScheduleCheckpointStatus.COMPLETED || next == RegionalScheduleCheckpointStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == RegionalScheduleCheckpointStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == RegionalScheduleCheckpointStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(RegionalScheduleCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional schedule checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netValue() {
        return Math.round(((double) bookingDate + budget) * 100.0) / 100.0;
    }

    public RegionalScheduleCheckpoint copy() {
        return new RegionalScheduleCheckpoint(
                code,
                title,
                bookingDate,
                segment,
                notes,
                batchSize,
                updatedAt,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
