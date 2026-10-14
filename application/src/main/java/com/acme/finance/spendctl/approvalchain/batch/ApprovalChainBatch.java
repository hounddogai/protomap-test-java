package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.kit.text.Text;

/** A approval chain batch. Its code is unique within a tenant. */
public final class ApprovalChainBatch {
    private final String code;
    private final String title;
    private final double budget;
    private int version;
    private final int batchSize;
    private final String costCenter;
    private ApprovalChainBatchStatus status;

    public ApprovalChainBatch(
            String code,
            String title,
            double budget,
            int version,
            int batchSize,
            String costCenter,
            ApprovalChainBatchStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.version = version;
        this.batchSize = batchSize;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public ApprovalChainBatchStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ApprovalChainBatchStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == ApprovalChainBatchStatus.REVOKED || next == ApprovalChainBatchStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveLoad() {
        return Math.round(((double) batchSize - budget) * 100.0) / 100.0;
    }

    public ApprovalChainBatch copy() {
        return new ApprovalChainBatch(code, title, budget, version, batchSize, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
