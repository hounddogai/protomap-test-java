package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.kit.text.Text;

/** One batched tax lot allocation, with what the planners need to act on it. */
public final class BatchedTaxLotAllocation {
    private final String code;
    private final String name;
    private final int retries;
    private final double interestRate;
    private int createdAt;
    private double ceiling;
    private final double approvalLimit;
    private String glAccount;
    private final double maximum;
    private BatchedTaxLotAllocationStatus status;

    public BatchedTaxLotAllocation(
            String code,
            String name,
            int retries,
            double interestRate,
            int createdAt,
            double ceiling,
            double approvalLimit,
            String glAccount,
            double maximum,
            BatchedTaxLotAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.interestRate = interestRate;
        this.createdAt = createdAt;
        this.ceiling = ceiling;
        this.approvalLimit = approvalLimit;
        this.glAccount = glAccount;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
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

    public double getMaximum() {
        return maximum;
    }

    public BatchedTaxLotAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedTaxLotAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedTaxLotAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BatchedTaxLotAllocationStatus.VALIDATED || next == BatchedTaxLotAllocationStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedTaxLotAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched tax lot allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedLoad() {
        return Math.round(interestRate * approvalLimit * 100.0) / 100.0;
    }

    public BatchedTaxLotAllocation copy() {
        return new BatchedTaxLotAllocation(
                code,
                name,
                retries,
                interestRate,
                createdAt,
                ceiling,
                approvalLimit,
                glAccount,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
