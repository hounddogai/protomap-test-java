package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.text.Text;

/** One renewal draft, with what the planners need to act on it. */
public final class RenewalDraft {
    private final String code;
    private final String name;
    private final String source;
    private final double ceiling;
    private final double margin;
    private final String invoiceRef;
    private final int attempts;
    private final String contactEmail;
    private final int valueDate;
    private final boolean active;
    private RenewalDraftStatus status;

    public RenewalDraft(
            String code,
            String name,
            String source,
            double ceiling,
            double margin,
            String invoiceRef,
            int attempts,
            String contactEmail,
            int valueDate,
            boolean active,
            RenewalDraftStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.ceiling = ceiling;
        this.margin = margin;
        this.invoiceRef = invoiceRef;
        this.attempts = attempts;
        this.contactEmail = contactEmail;
        this.valueDate = valueDate;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getMargin() {
        return margin;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isActive() {
        return active;
    }

    public RenewalDraftStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RenewalDraftStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RenewalDraftStatus.REJECTED || next == RenewalDraftStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == RenewalDraftStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RenewalDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "renewal draft", code);
    }

    public double weightedTotal() {
        return Math.round((ceiling - margin) * 100.0) / 100.0;
    }

    public RenewalDraft copy() {
        return new RenewalDraft(
                code,
                name,
                source,
                ceiling,
                margin,
                invoiceRef,
                attempts,
                contactEmail,
                valueDate,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
