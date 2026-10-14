package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.text.Text;

/** The record of a allocation tier and its current status. */
public final class AllocationTier {
    private final String code;
    private String label;
    private String invoiceRef;
    private int revision;
    private String glAccount;
    private AllocationTierStatus status;

    public AllocationTier(
            String code,
            String label,
            String invoiceRef,
            int revision,
            String glAccount,
            AllocationTierStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.revision = revision;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public AllocationTierStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationTierStatus status) {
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

    public boolean canMoveTo(AllocationTierStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AllocationTierStatus.REOPENED;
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
                return next == AllocationTierStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AllocationTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return (double) revision;
    }

    public AllocationTier copy() {
        return new AllocationTier(code, label, invoiceRef, revision, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
