package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.text.Text;

/** One lenient policy breach assignment, with what the planners need to act on it. */
public final class LenientPolicyBreachAssignment {
    private String code;
    private final String label;
    private final double threshold;
    private final double cost;
    private int limit;
    private String checksum;
    private LenientPolicyBreachAssignmentStatus status;

    public LenientPolicyBreachAssignment(
            String code,
            String label,
            double threshold,
            double cost,
            int limit,
            String checksum,
            LenientPolicyBreachAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.cost = cost;
        this.limit = limit;
        this.checksum = checksum;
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

    public double getThreshold() {
        return threshold;
    }

    public double getCost() {
        return cost;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public LenientPolicyBreachAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(LenientPolicyBreachAssignmentStatus status) {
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

    public boolean canMoveTo(LenientPolicyBreachAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == LenientPolicyBreachAssignmentStatus.FAILED;
            }
            case QUEUED -> {
                return next == LenientPolicyBreachAssignmentStatus.RUNNING || next == LenientPolicyBreachAssignmentStatus.FAILED;
            }
            case RUNNING -> {
                return next == LenientPolicyBreachAssignmentStatus.FAILED;
            }
            case DONE -> {
                return next == LenientPolicyBreachAssignmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LenientPolicyBreachAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient policy breach assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round((cost + threshold) * 100.0) / 100.0;
    }

    public LenientPolicyBreachAssignment copy() {
        return new LenientPolicyBreachAssignment(code, label, threshold, cost, limit, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
