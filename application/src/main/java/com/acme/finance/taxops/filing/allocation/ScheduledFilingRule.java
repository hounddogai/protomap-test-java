package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.text.Text;

/** A scheduled filing rule. Its code is unique within a tenant. */
public final class ScheduledFilingRule {
    private final String code;
    private final String title;
    private String notes;
    private final int sequence;
    private int bookingDate;
    private final int graceDays;
    private String category;
    private final int quantity;
    private int startsAt;
    private ScheduledFilingRuleStatus status;

    public ScheduledFilingRule(
            String code,
            String title,
            String notes,
            int sequence,
            int bookingDate,
            int graceDays,
            String category,
            int quantity,
            int startsAt,
            ScheduledFilingRuleStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.sequence = sequence;
        this.bookingDate = bookingDate;
        this.graceDays = graceDays;
        this.category = category;
        this.quantity = quantity;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getSequence() {
        return sequence;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public ScheduledFilingRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledFilingRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledFilingRuleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ScheduledFilingRuleStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == ScheduledFilingRuleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledFilingRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled filing rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "scheduled filing rule", code);
    }

    public double projectedLoad() {
        return Math.round(((double) graceDays + (double) quantity) * 100.0) / 100.0;
    }

    public ScheduledFilingRule copy() {
        return new ScheduledFilingRule(
                code,
                title,
                notes,
                sequence,
                bookingDate,
                graceDays,
                category,
                quantity,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
