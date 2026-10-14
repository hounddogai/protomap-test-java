package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a fallback consolidation allocation and its current status. */
public final class FallbackConsolidationAllocation {
    private final String code;
    private String title;
    private final String ledgerCode;
    private double threshold;
    private String counterparty;
    private double approvalLimit;
    private FallbackConsolidationAllocationStatus status;

    public FallbackConsolidationAllocation(
            String code,
            String title,
            String ledgerCode,
            double threshold,
            String counterparty,
            double approvalLimit,
            FallbackConsolidationAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.threshold = threshold;
        this.counterparty = counterparty;
        this.approvalLimit = approvalLimit;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public FallbackConsolidationAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackConsolidationAllocationStatus status) {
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

    public boolean canMoveTo(FallbackConsolidationAllocationStatus next) {
        switch (status) {
            case NEW -> {
                return next == FallbackConsolidationAllocationStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == FallbackConsolidationAllocationStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(FallbackConsolidationAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback consolidation allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveValue() {
        return Math.round((threshold + approvalLimit) * 100.0) / 100.0;
    }

    public FallbackConsolidationAllocation copy() {
        return new FallbackConsolidationAllocation(
                code,
                title,
                ledgerCode,
                threshold,
                counterparty,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
