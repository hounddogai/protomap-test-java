package com.acme.finance.revrec.deferral.allocation;

import com.acme.finance.kit.text.Text;

/** A deferral batch as the deferral team keeps it. */
public final class DeferralBatch {
    private final String code;
    private final String name;
    private final double budget;
    private final int sequence;
    private final String externalRef;
    private final double ratio;
    private final int priority;
    private DeferralBatchStatus status;

    public DeferralBatch(
            String code,
            String name,
            double budget,
            int sequence,
            String externalRef,
            double ratio,
            int priority,
            DeferralBatchStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.sequence = sequence;
        this.externalRef = externalRef;
        this.ratio = ratio;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public int getSequence() {
        return sequence;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getRatio() {
        return ratio;
    }

    public int getPriority() {
        return priority;
    }

    public DeferralBatchStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DeferralBatchStatus next) {
        switch (status) {
            case OPEN -> {
                return next == DeferralBatchStatus.IN_REVIEW || next == DeferralBatchStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DeferralBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedValue() {
        return Math.round((double) sequence * (double) priority * 100.0) / 100.0;
    }

    public DeferralBatch copy() {
        return new DeferralBatch(code, name, budget, sequence, externalRef, ratio, priority, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
