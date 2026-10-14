package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.text.Text;

/** A consolidation threshold. Its code is unique within a tenant. */
public final class ConsolidationThreshold {
    private final String code;
    private String title;
    private final int attempts;
    private String contactEmail;
    private String invoiceRef;
    private final double ceiling;
    private final int graceDays;
    private final int valueDate;
    private ConsolidationThresholdStatus status;

    public ConsolidationThreshold(
            String code,
            String title,
            int attempts,
            String contactEmail,
            String invoiceRef,
            double ceiling,
            int graceDays,
            int valueDate,
            ConsolidationThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.contactEmail = contactEmail;
        this.invoiceRef = invoiceRef;
        this.ceiling = ceiling;
        this.graceDays = graceDays;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public ConsolidationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ConsolidationThresholdStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ConsolidationThresholdStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ConsolidationThresholdStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "consolidation threshold", code);
    }

    public double weightedTotal() {
        return Math.round((ceiling - (double) attempts) * 100.0) / 100.0;
    }

    public ConsolidationThreshold copy() {
        return new ConsolidationThreshold(
                code,
                title,
                attempts,
                contactEmail,
                invoiceRef,
                ceiling,
                graceDays,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
