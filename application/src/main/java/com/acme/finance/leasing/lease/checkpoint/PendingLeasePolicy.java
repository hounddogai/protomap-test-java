package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.text.Text;

/** One pending lease policy, with what the planners need to act on it. */
public final class PendingLeasePolicy {
    private final String code;
    private String name;
    private int batchSize;
    private final String invoiceRef;
    private final String reviewer;
    private final String description;
    private final String category;
    private final double principal;
    private final String entityCode;
    private double taxRate;
    private PendingLeasePolicyStatus status;

    public PendingLeasePolicy(
            String code,
            String name,
            int batchSize,
            String invoiceRef,
            String reviewer,
            String description,
            String category,
            double principal,
            String entityCode,
            double taxRate,
            PendingLeasePolicyStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.invoiceRef = invoiceRef;
        this.reviewer = reviewer;
        this.description = description;
        this.category = category;
        this.principal = principal;
        this.entityCode = entityCode;
        this.taxRate = taxRate;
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

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getDescription() {
        return description;
    }

    public String getCategory() {
        return category;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public PendingLeasePolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PendingLeasePolicyStatus status) {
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

    public boolean canMoveTo(PendingLeasePolicyStatus next) {
        switch (status) {
            case NEW -> {
                return next == PendingLeasePolicyStatus.QUEUED;
            }
            case QUEUED -> {
                return next == PendingLeasePolicyStatus.RUNNING;
            }
            case RUNNING -> {
                return next == PendingLeasePolicyStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingLeasePolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending lease policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pending lease policy", code);
    }

    public double effectiveValue() {
        return Math.round((principal + taxRate) * 100.0) / 100.0;
    }

    public PendingLeasePolicy copy() {
        return new PendingLeasePolicy(
                code,
                name,
                batchSize,
                invoiceRef,
                reviewer,
                description,
                category,
                principal,
                entityCode,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
