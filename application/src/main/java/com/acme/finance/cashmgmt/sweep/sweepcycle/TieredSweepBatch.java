package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.text.Text;

/** One tiered sweep batch, with what the planners need to act on it. */
public final class TieredSweepBatch {
    private final String code;
    private final String name;
    private final String segment;
    private final String reviewer;
    private final double amount;
    private final String category;
    private TieredSweepBatchStatus status;

    public TieredSweepBatch(
            String code,
            String name,
            String segment,
            String reviewer,
            double amount,
            String category,
            TieredSweepBatchStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.reviewer = reviewer;
        this.amount = amount;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public TieredSweepBatchStatus getStatus() {
        return status;
    }

    public void setStatus(TieredSweepBatchStatus status) {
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

    public boolean canMoveTo(TieredSweepBatchStatus next) {
        switch (status) {
            case OPEN -> {
                return next == TieredSweepBatchStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == TieredSweepBatchStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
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

    public void moveTo(TieredSweepBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered sweep batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return amount;
    }

    public TieredSweepBatch copy() {
        return new TieredSweepBatch(code, name, segment, reviewer, amount, category, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
