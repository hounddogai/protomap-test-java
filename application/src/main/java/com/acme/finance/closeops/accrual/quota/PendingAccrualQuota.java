package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.text.Text;

/** A pending accrual quota. Its code is unique within a tenant. */
public final class PendingAccrualQuota {
    private final String code;
    private final String label;
    private final String title;
    private final String ownerId;
    private final int sequence;
    private final boolean approved;
    private final double ceiling;
    private final int capacity;
    private final double amount;
    private final double taxRate;
    private final String segment;
    private PendingAccrualQuotaStatus status;

    public PendingAccrualQuota(
            String code,
            String label,
            String title,
            String ownerId,
            int sequence,
            boolean approved,
            double ceiling,
            int capacity,
            double amount,
            double taxRate,
            String segment,
            PendingAccrualQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.ownerId = ownerId;
        this.sequence = sequence;
        this.approved = approved;
        this.ceiling = ceiling;
        this.capacity = capacity;
        this.amount = amount;
        this.taxRate = taxRate;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTitle() {
        return title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getSequence() {
        return sequence;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getAmount() {
        return amount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSegment() {
        return segment;
    }

    public PendingAccrualQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(PendingAccrualQuotaStatus status) {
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

    public boolean canMoveTo(PendingAccrualQuotaStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == PendingAccrualQuotaStatus.DONE || next == PendingAccrualQuotaStatus.FAILED;
            }
            case DONE -> {
                return next == PendingAccrualQuotaStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PendingAccrualQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending accrual quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedExposure() {
        return Math.round((taxRate - (double) capacity) * 100.0) / 100.0;
    }

    public PendingAccrualQuota copy() {
        return new PendingAccrualQuota(
                code,
                label,
                title,
                ownerId,
                sequence,
                approved,
                ceiling,
                capacity,
                amount,
                taxRate,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
