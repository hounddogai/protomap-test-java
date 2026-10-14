package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.text.Text;

/** A primary approval chain assignment. Its code is unique within a tenant. */
public final class PrimaryApprovalChainAssignment {
    private String code;
    private String label;
    private final int durationMinutes;
    private final int attempts;
    private String unit;
    private PrimaryApprovalChainAssignmentStatus status;

    public PrimaryApprovalChainAssignment(
            String code,
            String label,
            int durationMinutes,
            int attempts,
            String unit,
            PrimaryApprovalChainAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.attempts = attempts;
        this.unit = unit;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public PrimaryApprovalChainAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryApprovalChainAssignmentStatus status) {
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

    public boolean canMoveTo(PrimaryApprovalChainAssignmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PrimaryApprovalChainAssignmentStatus.ARCHIVED;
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

    public void moveTo(PrimaryApprovalChainAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary approval chain assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedValue() {
        return Math.round(((double) durationMinutes + (double) attempts) * 100.0) / 100.0;
    }

    public PrimaryApprovalChainAssignment copy() {
        return new PrimaryApprovalChainAssignment(code, label, durationMinutes, attempts, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
