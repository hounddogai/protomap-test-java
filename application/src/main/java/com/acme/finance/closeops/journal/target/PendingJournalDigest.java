package com.acme.finance.closeops.journal.target;

import com.acme.finance.kit.text.Text;

/** A pending journal digest as the journal team keeps it. */
public final class PendingJournalDigest {
    private final String code;
    private final String label;
    private final String name;
    private final int bookingDate;
    private final String category;
    private final double fxRate;
    private PendingJournalDigestStatus status;

    public PendingJournalDigest(
            String code,
            String label,
            String name,
            int bookingDate,
            String category,
            double fxRate,
            PendingJournalDigestStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.bookingDate = bookingDate;
        this.category = category;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getName() {
        return name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getCategory() {
        return category;
    }

    public double getFxRate() {
        return fxRate;
    }

    public PendingJournalDigestStatus getStatus() {
        return status;
    }

    public void setStatus(PendingJournalDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingJournalDigestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingJournalDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending journal digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "pending journal digest", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) bookingDate + fxRate) * 100.0) / 100.0;
    }

    public PendingJournalDigest copy() {
        return new PendingJournalDigest(code, label, name, bookingDate, category, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
