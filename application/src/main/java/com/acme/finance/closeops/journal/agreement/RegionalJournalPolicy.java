package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.text.Text;

/** A regional journal policy. Its code is unique within a tenant. */
public final class RegionalJournalPolicy {
    private final String code;
    private String name;
    private String invoiceRef;
    private final String notes;
    private int priority;
    private int windowDays;
    private final String country;
    private final double threshold;
    private final int attempts;
    private final String source;
    private RegionalJournalPolicyStatus status;

    public RegionalJournalPolicy(
            String code,
            String name,
            String invoiceRef,
            String notes,
            int priority,
            int windowDays,
            String country,
            double threshold,
            int attempts,
            String source,
            RegionalJournalPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.notes = notes;
        this.priority = priority;
        this.windowDays = windowDays;
        this.country = country;
        this.threshold = threshold;
        this.attempts = attempts;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getNotes() {
        return notes;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getCountry() {
        return country;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getSource() {
        return source;
    }

    public RegionalJournalPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalJournalPolicyStatus status) {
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

    public boolean canMoveTo(RegionalJournalPolicyStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == RegionalJournalPolicyStatus.SCHEDULED || next == RegionalJournalPolicyStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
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
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalJournalPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional journal policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "regional journal policy", code);
    }

    public double projectedExposure() {
        return Math.round((threshold + (double) priority) * 100.0) / 100.0;
    }

    public RegionalJournalPolicy copy() {
        return new RegionalJournalPolicy(
                code,
                name,
                invoiceRef,
                notes,
                priority,
                windowDays,
                country,
                threshold,
                attempts,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
