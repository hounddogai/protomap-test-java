package com.acme.finance.spendctl.approvalchain.cycle;

import com.acme.finance.kit.text.Text;

/** A batched approval chain cycle. Its code is unique within a tenant. */
public final class BatchedApprovalChainCycle {
    private final String code;
    private String name;
    private String ledgerCode;
    private int priority;
    private int sequence;
    private String reviewer;
    private final double exposure;
    private final int tenorDays;
    private final String category;
    private final double ratio;
    private BatchedApprovalChainCycleStatus status;

    public BatchedApprovalChainCycle(
            String code,
            String name,
            String ledgerCode,
            int priority,
            int sequence,
            String reviewer,
            double exposure,
            int tenorDays,
            String category,
            double ratio,
            BatchedApprovalChainCycleStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.priority = priority;
        this.sequence = sequence;
        this.reviewer = reviewer;
        this.exposure = exposure;
        this.tenorDays = tenorDays;
        this.category = category;
        this.ratio = ratio;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getExposure() {
        return exposure;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getCategory() {
        return category;
    }

    public double getRatio() {
        return ratio;
    }

    public BatchedApprovalChainCycleStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedApprovalChainCycleStatus status) {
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

    public boolean canMoveTo(BatchedApprovalChainCycleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == BatchedApprovalChainCycleStatus.REJECTED || next == BatchedApprovalChainCycleStatus.WITHDRAWN;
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

    public void moveTo(BatchedApprovalChainCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched approval chain cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "batched approval chain cycle", code);
    }

    public double projectedLoad() {
        return Math.round(((double) priority - exposure) * 100.0) / 100.0;
    }

    public BatchedApprovalChainCycle copy() {
        return new BatchedApprovalChainCycle(
                code,
                name,
                ledgerCode,
                priority,
                sequence,
                reviewer,
                exposure,
                tenorDays,
                category,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
