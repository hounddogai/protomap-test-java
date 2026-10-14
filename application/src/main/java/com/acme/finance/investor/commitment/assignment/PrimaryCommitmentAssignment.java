package com.acme.finance.investor.commitment.assignment;

import com.acme.finance.kit.text.Text;

/** A primary commitment assignment. Its code is unique within a tenant. */
public final class PrimaryCommitmentAssignment {
    private String code;
    private String label;
    private final String unit;
    private String counterparty;
    private final int limit;
    private final String region;
    private final int graceDays;
    private double approvalLimit;
    private final String source;
    private final boolean active;
    private final int attempts;
    private PrimaryCommitmentAssignmentStatus status;

    public PrimaryCommitmentAssignment(
            String code,
            String label,
            String unit,
            String counterparty,
            int limit,
            String region,
            int graceDays,
            double approvalLimit,
            String source,
            boolean active,
            int attempts,
            PrimaryCommitmentAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.counterparty = counterparty;
        this.limit = limit;
        this.region = region;
        this.graceDays = graceDays;
        this.approvalLimit = approvalLimit;
        this.source = source;
        this.active = active;
        this.attempts = attempts;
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

    public String getUnit() {
        return unit;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public int getLimit() {
        return limit;
    }

    public String getRegion() {
        return region;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getSource() {
        return source;
    }

    public boolean isActive() {
        return active;
    }

    public int getAttempts() {
        return attempts;
    }

    public PrimaryCommitmentAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryCommitmentAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryCommitmentAssignmentStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PrimaryCommitmentAssignmentStatus.READY;
            }
            case WARMING -> {
                return next == PrimaryCommitmentAssignmentStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryCommitmentAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary commitment assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "primary commitment assignment", code);
    }

    public double effectiveExposure() {
        return Math.round((approvalLimit - (double) limit) * 100.0) / 100.0;
    }

    public PrimaryCommitmentAssignment copy() {
        return new PrimaryCommitmentAssignment(
                code,
                label,
                unit,
                counterparty,
                limit,
                region,
                graceDays,
                approvalLimit,
                source,
                active,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
