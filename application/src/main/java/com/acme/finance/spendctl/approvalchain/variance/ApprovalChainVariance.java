package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.text.Text;

/** A approval chain variance as the approval chain team keeps it. */
public final class ApprovalChainVariance {
    private String code;
    private final String name;
    private String invoiceRef;
    private String ledgerCode;
    private double fxRate;
    private final String summary;
    private int expiresAt;
    private final String description;
    private ApprovalChainVarianceStatus status;

    public ApprovalChainVariance(
            String code,
            String name,
            String invoiceRef,
            String ledgerCode,
            double fxRate,
            String summary,
            int expiresAt,
            String description,
            ApprovalChainVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.ledgerCode = ledgerCode;
        this.fxRate = fxRate;
        this.summary = summary;
        this.expiresAt = expiresAt;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getSummary() {
        return summary;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getDescription() {
        return description;
    }

    public ApprovalChainVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainVarianceStatus status) {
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

    public boolean canMoveTo(ApprovalChainVarianceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ApprovalChainVarianceStatus.IN_PROGRESS || next == ApprovalChainVarianceStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ApprovalChainVarianceStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedValue() {
        return Math.round(fxRate * (double) expiresAt * 100.0) / 100.0;
    }

    public ApprovalChainVariance copy() {
        return new ApprovalChainVariance(
                code,
                name,
                invoiceRef,
                ledgerCode,
                fxRate,
                summary,
                expiresAt,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
