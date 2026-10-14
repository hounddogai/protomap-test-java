package com.acme.finance.closeops.journal.policy;

import com.acme.finance.kit.text.Text;

/** A journal policy as the journal team keeps it. */
public final class JournalPolicy {
    private final String code;
    private final String title;
    private final String region;
    private int version;
    private final String notes;
    private final int bookingDate;
    private final double threshold;
    private final int retries;
    private final int attempts;
    private final String ledgerCode;
    private JournalPolicyStatus status;

    public JournalPolicy(
            String code,
            String title,
            String region,
            int version,
            String notes,
            int bookingDate,
            double threshold,
            int retries,
            int attempts,
            String ledgerCode,
            JournalPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.version = version;
        this.notes = notes;
        this.bookingDate = bookingDate;
        this.threshold = threshold;
        this.retries = retries;
        this.attempts = attempts;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getRegion() {
        return region;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getNotes() {
        return notes;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getRetries() {
        return retries;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public JournalPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(JournalPolicyStatus status) {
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

    public boolean canMoveTo(JournalPolicyStatus next) {
        switch (status) {
            case CREATED -> {
                return next == JournalPolicyStatus.VALIDATED || next == JournalPolicyStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == JournalPolicyStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(JournalPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "journal policy", code);
    }

    public double netExposure() {
        return Math.round(((double) bookingDate - threshold) * 100.0) / 100.0;
    }

    public JournalPolicy copy() {
        return new JournalPolicy(
                code,
                title,
                region,
                version,
                notes,
                bookingDate,
                threshold,
                retries,
                attempts,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
