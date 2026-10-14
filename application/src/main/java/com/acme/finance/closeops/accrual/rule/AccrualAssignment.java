package com.acme.finance.closeops.accrual.rule;

import com.acme.finance.kit.text.Text;

/** A accrual assignment as the accrual team keeps it. */
public final class AccrualAssignment {
    private final String code;
    private final String name;
    private final String reviewer;
    private final String summary;
    private final String currency;
    private final int valueDate;
    private final double margin;
    private final int bookingDate;
    private AccrualAssignmentStatus status;

    public AccrualAssignment(
            String code,
            String name,
            String reviewer,
            String summary,
            String currency,
            int valueDate,
            double margin,
            int bookingDate,
            AccrualAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.summary = summary;
        this.currency = currency;
        this.valueDate = valueDate;
        this.margin = margin;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getSummary() {
        return summary;
    }

    public String getCurrency() {
        return currency;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getMargin() {
        return margin;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public AccrualAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualAssignmentStatus status) {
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

    public boolean canMoveTo(AccrualAssignmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == AccrualAssignmentStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == AccrualAssignmentStatus.SUSPENDED || next == AccrualAssignmentStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AccrualAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "accrual assignment", code);
    }

    public double projectedValue() {
        return Math.round((double) valueDate * margin * 100.0) / 100.0;
    }

    public AccrualAssignment copy() {
        return new AccrualAssignment(code, name, reviewer, summary, currency, valueDate, margin, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
