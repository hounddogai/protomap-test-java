package com.acme.finance.closeops.reconciliation.milestone;

import com.acme.finance.kit.text.Text;

/** One reconciliation entry, with what the planners need to act on it. */
public final class ReconciliationEntry {
    private final String code;
    private final String label;
    private final boolean active;
    private final int bookingDate;
    private final int priority;
    private int expiresAt;
    private ReconciliationEntryStatus status;

    public ReconciliationEntry(
            String code,
            String label,
            boolean active,
            int bookingDate,
            int priority,
            int expiresAt,
            ReconciliationEntryStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.bookingDate = bookingDate;
        this.priority = priority;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isActive() {
        return active;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getPriority() {
        return priority;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public ReconciliationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationEntryStatus status) {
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

    public boolean canMoveTo(ReconciliationEntryStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ReconciliationEntryStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == ReconciliationEntryStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "reconciliation entry", code);
    }

    public double effectiveTotal() {
        return Math.round((double) bookingDate * (double) expiresAt * 100.0) / 100.0;
    }

    public ReconciliationEntry copy() {
        return new ReconciliationEntry(code, label, active, bookingDate, priority, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
