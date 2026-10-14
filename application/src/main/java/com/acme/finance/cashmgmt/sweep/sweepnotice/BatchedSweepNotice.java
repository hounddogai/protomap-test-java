package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.text.Text;

/** One batched sweep notice, with what the planners need to act on it. */
public final class BatchedSweepNotice {
    private final String code;
    private final String name;
    private final int sequence;
    private final double interestRate;
    private final double approvalLimit;
    private final double budget;
    private final int graceDays;
    private final double ceiling;
    private BatchedSweepNoticeStatus status;

    public BatchedSweepNotice(
            String code,
            String name,
            int sequence,
            double interestRate,
            double approvalLimit,
            double budget,
            int graceDays,
            double ceiling,
            BatchedSweepNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.sequence = sequence;
        this.interestRate = interestRate;
        this.approvalLimit = approvalLimit;
        this.budget = budget;
        this.graceDays = graceDays;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getSequence() {
        return sequence;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getBudget() {
        return budget;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getCeiling() {
        return ceiling;
    }

    public BatchedSweepNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedSweepNoticeStatus status) {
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

    public boolean canMoveTo(BatchedSweepNoticeStatus next) {
        switch (status) {
            case NEW -> {
                return next == BatchedSweepNoticeStatus.RUNNING || next == BatchedSweepNoticeStatus.DONE;
            }
            case QUEUED -> {
                return next == BatchedSweepNoticeStatus.DONE;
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

    public void moveTo(BatchedSweepNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched sweep notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "batched sweep notice", code);
    }

    public double effectiveLoad() {
        return Math.round((interestRate - budget) * 100.0) / 100.0;
    }

    public BatchedSweepNotice copy() {
        return new BatchedSweepNotice(
                code,
                name,
                sequence,
                interestRate,
                approvalLimit,
                budget,
                graceDays,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
