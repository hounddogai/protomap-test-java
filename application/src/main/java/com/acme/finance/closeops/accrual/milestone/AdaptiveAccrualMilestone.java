package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.text.Text;

/** A adaptive accrual milestone. Its code is unique within a tenant. */
public final class AdaptiveAccrualMilestone {
    private final String code;
    private final String label;
    private final int capacity;
    private final boolean archived;
    private final int bookingDate;
    private final boolean visible;
    private AdaptiveAccrualMilestoneStatus status;

    public AdaptiveAccrualMilestone(
            String code,
            String label,
            int capacity,
            boolean archived,
            int bookingDate,
            boolean visible,
            AdaptiveAccrualMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.archived = archived;
        this.bookingDate = bookingDate;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public boolean isVisible() {
        return visible;
    }

    public AdaptiveAccrualMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveAccrualMilestoneStatus status) {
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

    public boolean canMoveTo(AdaptiveAccrualMilestoneStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AdaptiveAccrualMilestoneStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == AdaptiveAccrualMilestoneStatus.DRAINING || next == AdaptiveAccrualMilestoneStatus.STOPPED;
            }
            case DRAINING -> {
                return next == AdaptiveAccrualMilestoneStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveAccrualMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive accrual milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedVolume() {
        return Math.round(((double) capacity + (double) bookingDate) * 100.0) / 100.0;
    }

    public AdaptiveAccrualMilestone copy() {
        return new AdaptiveAccrualMilestone(code, label, capacity, archived, bookingDate, visible, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
