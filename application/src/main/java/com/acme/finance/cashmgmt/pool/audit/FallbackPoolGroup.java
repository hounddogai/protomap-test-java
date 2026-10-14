package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.text.Text;

/** One fallback pool group, with what the planners need to act on it. */
public final class FallbackPoolGroup {
    private final String code;
    private final String label;
    private final int sequence;
    private final String region;
    private final String reviewer;
    private final double ceiling;
    private final double margin;
    private final double budget;
    private FallbackPoolGroupStatus status;

    public FallbackPoolGroup(
            String code,
            String label,
            int sequence,
            String region,
            String reviewer,
            double ceiling,
            double margin,
            double budget,
            FallbackPoolGroupStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.region = region;
        this.reviewer = reviewer;
        this.ceiling = ceiling;
        this.margin = margin;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getSequence() {
        return sequence;
    }

    public String getRegion() {
        return region;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getMargin() {
        return margin;
    }

    public double getBudget() {
        return budget;
    }

    public FallbackPoolGroupStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPoolGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackPoolGroupStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == FallbackPoolGroupStatus.SUSPENDED || next == FallbackPoolGroupStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == FallbackPoolGroupStatus.SUSPENDED || next == FallbackPoolGroupStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == FallbackPoolGroupStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(FallbackPoolGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback pool group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netValue() {
        return Math.round((double) sequence * budget * 100.0) / 100.0;
    }

    public FallbackPoolGroup copy() {
        return new FallbackPoolGroup(code, label, sequence, region, reviewer, ceiling, margin, budget, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
