package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.text.Text;

/** A seasonal right of use audit. Its code is unique within a tenant. */
public final class SeasonalRightOfUseAudit {
    private String code;
    private String label;
    private final double amount;
    private double weight;
    private final double approvalLimit;
    private String glAccount;
    private final String invoiceRef;
    private SeasonalRightOfUseAuditStatus status;

    public SeasonalRightOfUseAudit(
            String code,
            String label,
            double amount,
            double weight,
            double approvalLimit,
            String glAccount,
            String invoiceRef,
            SeasonalRightOfUseAuditStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.weight = weight;
        this.approvalLimit = approvalLimit;
        this.glAccount = glAccount;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getAmount() {
        return amount;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public SeasonalRightOfUseAuditStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalRightOfUseAuditStatus status) {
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

    public boolean canMoveTo(SeasonalRightOfUseAuditStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SeasonalRightOfUseAuditStatus.ACTIVE || next == SeasonalRightOfUseAuditStatus.CLOSED;
            }
            case PENDING -> {
                return next == SeasonalRightOfUseAuditStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == SeasonalRightOfUseAuditStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalRightOfUseAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal right of use audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "seasonal right of use audit", code);
    }

    public double projectedExposure() {
        return Math.round(approvalLimit * amount * 100.0) / 100.0;
    }

    public SeasonalRightOfUseAudit copy() {
        return new SeasonalRightOfUseAudit(code, label, amount, weight, approvalLimit, glAccount, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
