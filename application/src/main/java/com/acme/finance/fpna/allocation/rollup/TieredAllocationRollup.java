package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.text.Text;

/** The record of a tiered allocation rollup and its current status. */
public final class TieredAllocationRollup {
    private String code;
    private final String label;
    private final double maximum;
    private final double budget;
    private double approvalLimit;
    private final double floorValue;
    private TieredAllocationRollupStatus status;

    public TieredAllocationRollup(
            String code,
            String label,
            double maximum,
            double budget,
            double approvalLimit,
            double floorValue,
            TieredAllocationRollupStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.budget = budget;
        this.approvalLimit = approvalLimit;
        this.floorValue = floorValue;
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

    public double getMaximum() {
        return maximum;
    }

    public double getBudget() {
        return budget;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public TieredAllocationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(TieredAllocationRollupStatus status) {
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

    public boolean canMoveTo(TieredAllocationRollupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == TieredAllocationRollupStatus.DONE || next == TieredAllocationRollupStatus.FAILED;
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

    public void moveTo(TieredAllocationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered allocation rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "tiered allocation rollup", code);
    }

    public double netLoad() {
        return Math.round(approvalLimit * maximum * 100.0) / 100.0;
    }

    public TieredAllocationRollup copy() {
        return new TieredAllocationRollup(code, label, maximum, budget, approvalLimit, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
