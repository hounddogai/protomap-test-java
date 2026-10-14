package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.text.Text;

/** One scheduled nav adjustment, with what the planners need to act on it. */
public final class ScheduledNavAdjustment {
    private String code;
    private String title;
    private String entityCode;
    private final double budget;
    private int tenorDays;
    private int bookingDate;
    private ScheduledNavAdjustmentStatus status;

    public ScheduledNavAdjustment(
            String code,
            String title,
            String entityCode,
            double budget,
            int tenorDays,
            int bookingDate,
            ScheduledNavAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.budget = budget;
        this.tenorDays = tenorDays;
        this.bookingDate = bookingDate;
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

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getBudget() {
        return budget;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public ScheduledNavAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledNavAdjustmentStatus status) {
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

    public boolean canMoveTo(ScheduledNavAdjustmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScheduledNavAdjustmentStatus.SCHEDULED || next == ScheduledNavAdjustmentStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == ScheduledNavAdjustmentStatus.COMPLETED || next == ScheduledNavAdjustmentStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == ScheduledNavAdjustmentStatus.COMPLETED || next == ScheduledNavAdjustmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ScheduledNavAdjustmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledNavAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled nav adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled nav adjustment", code);
    }

    public double netTotal() {
        return Math.round((budget - (double) tenorDays) * 100.0) / 100.0;
    }

    public ScheduledNavAdjustment copy() {
        return new ScheduledNavAdjustment(code, title, entityCode, budget, tenorDays, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
