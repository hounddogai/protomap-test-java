package com.acme.finance.taxops.nexus.entry;

import com.acme.finance.kit.text.Text;

/** A rolling nexus entry as the nexus team keeps it. */
public final class RollingNexusEntry {
    private final String code;
    private final String label;
    private final double ratio;
    private final String notes;
    private final double amount;
    private final String summary;
    private final double budget;
    private final int bookingDate;
    private RollingNexusEntryStatus status;

    public RollingNexusEntry(
            String code,
            String label,
            double ratio,
            String notes,
            double amount,
            String summary,
            double budget,
            int bookingDate,
            RollingNexusEntryStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.notes = notes;
        this.amount = amount;
        this.summary = summary;
        this.budget = budget;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRatio() {
        return ratio;
    }

    public String getNotes() {
        return notes;
    }

    public double getAmount() {
        return amount;
    }

    public String getSummary() {
        return summary;
    }

    public double getBudget() {
        return budget;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public RollingNexusEntryStatus getStatus() {
        return status;
    }

    public void setStatus(RollingNexusEntryStatus status) {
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

    public boolean canMoveTo(RollingNexusEntryStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RollingNexusEntryStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RollingNexusEntryStatus.SUSPENDED || next == RollingNexusEntryStatus.CLOSED;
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

    public void moveTo(RollingNexusEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling nexus entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) bookingDate - amount) * 100.0) / 100.0;
    }

    public RollingNexusEntry copy() {
        return new RollingNexusEntry(code, label, ratio, notes, amount, summary, budget, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
