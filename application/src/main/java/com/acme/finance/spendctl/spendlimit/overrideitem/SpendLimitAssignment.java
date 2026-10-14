package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.text.Text;

/** One spend limit assignment, with what the planners need to act on it. */
public final class SpendLimitAssignment {
    private final String code;
    private final String name;
    private final int durationMinutes;
    private final String notes;
    private final String source;
    private final String externalRef;
    private final double discount;
    private SpendLimitAssignmentStatus status;

    public SpendLimitAssignment(
            String code,
            String name,
            int durationMinutes,
            String notes,
            String source,
            String externalRef,
            double discount,
            SpendLimitAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.notes = notes;
        this.source = source;
        this.externalRef = externalRef;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getNotes() {
        return notes;
    }

    public String getSource() {
        return source;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getDiscount() {
        return discount;
    }

    public SpendLimitAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitAssignmentStatus status) {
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

    public boolean canMoveTo(SpendLimitAssignmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == SpendLimitAssignmentStatus.SUSPENDED || next == SpendLimitAssignmentStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == SpendLimitAssignmentStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveLoad() {
        return Math.round((discount + (double) durationMinutes) * 100.0) / 100.0;
    }

    public SpendLimitAssignment copy() {
        return new SpendLimitAssignment(code, name, durationMinutes, notes, source, externalRef, discount, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
