package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.kit.text.Text;

/** A approval chain allocation as the approval chain team keeps it. */
public final class ApprovalChainAllocation {
    private final String code;
    private final String title;
    private final double taxRate;
    private final int batchSize;
    private final String description;
    private final double budget;
    private final String phone;
    private final String invoiceRef;
    private ApprovalChainAllocationStatus status;

    public ApprovalChainAllocation(
            String code,
            String title,
            double taxRate,
            int batchSize,
            String description,
            double budget,
            String phone,
            String invoiceRef,
            ApprovalChainAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.batchSize = batchSize;
        this.description = description;
        this.budget = budget;
        this.phone = phone;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getDescription() {
        return description;
    }

    public double getBudget() {
        return budget;
    }

    public String getPhone() {
        return phone;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public ApprovalChainAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainAllocationStatus status) {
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

    public boolean canMoveTo(ApprovalChainAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "approval chain allocation", code);
    }

    public double weightedVolume() {
        return Math.round(budget * (double) batchSize * 100.0) / 100.0;
    }

    public ApprovalChainAllocation copy() {
        return new ApprovalChainAllocation(
                code,
                title,
                taxRate,
                batchSize,
                description,
                budget,
                phone,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
