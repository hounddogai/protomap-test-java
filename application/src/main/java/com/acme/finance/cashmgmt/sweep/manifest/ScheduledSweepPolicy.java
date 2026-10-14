package com.acme.finance.cashmgmt.sweep.manifest;

import com.acme.finance.kit.text.Text;

/** A scheduled sweep policy. Its code is unique within a tenant. */
public final class ScheduledSweepPolicy {
    private final String code;
    private final String label;
    private final boolean visible;
    private final int limit;
    private final double interestRate;
    private ScheduledSweepPolicyStatus status;

    public ScheduledSweepPolicy(
            String code,
            String label,
            boolean visible,
            int limit,
            double interestRate,
            ScheduledSweepPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.limit = limit;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getLimit() {
        return limit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public ScheduledSweepPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledSweepPolicyStatus status) {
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

    public boolean canMoveTo(ScheduledSweepPolicyStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ScheduledSweepPolicyStatus.PUBLISHED || next == ScheduledSweepPolicyStatus.RETIRED;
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

    public void moveTo(ScheduledSweepPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled sweep policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled sweep policy", code);
    }

    public double weightedLoad() {
        return Math.round(interestRate * (double) limit * 100.0) / 100.0;
    }

    public ScheduledSweepPolicy copy() {
        return new ScheduledSweepPolicy(code, label, visible, limit, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
