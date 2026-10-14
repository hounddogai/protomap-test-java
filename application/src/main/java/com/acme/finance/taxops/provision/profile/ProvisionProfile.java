package com.acme.finance.taxops.provision.profile;

import com.acme.finance.kit.text.Text;

/** A provision profile as the provision team keeps it. */
public final class ProvisionProfile {
    private final String code;
    private final String label;
    private final double approvalLimit;
    private final String notes;
    private final String invoiceRef;
    private final String currency;
    private ProvisionProfileStatus status;

    public ProvisionProfile(
            String code,
            String label,
            double approvalLimit,
            String notes,
            String invoiceRef,
            String currency,
            ProvisionProfileStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.notes = notes;
        this.invoiceRef = invoiceRef;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getNotes() {
        return notes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getCurrency() {
        return currency;
    }

    public ProvisionProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionProfileStatus status) {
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

    public boolean canMoveTo(ProvisionProfileStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ProvisionProfileStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == ProvisionProfileStatus.RESOLVED || next == ProvisionProfileStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == ProvisionProfileStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ProvisionProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return approvalLimit;
    }

    public ProvisionProfile copy() {
        return new ProvisionProfile(code, label, approvalLimit, notes, invoiceRef, currency, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
