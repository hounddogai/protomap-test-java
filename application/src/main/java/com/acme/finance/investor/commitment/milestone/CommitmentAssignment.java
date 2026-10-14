package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a commitment assignment and its current status. */
public final class CommitmentAssignment {
    private String code;
    private String label;
    private final double approvalLimit;
    private final int durationMinutes;
    private final double interestRate;
    private final double principal;
    private String name;
    private CommitmentAssignmentStatus status;

    public CommitmentAssignment(
            String code,
            String label,
            double approvalLimit,
            int durationMinutes,
            double interestRate,
            double principal,
            String name,
            CommitmentAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.durationMinutes = durationMinutes;
        this.interestRate = interestRate;
        this.principal = principal;
        this.name = name;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public CommitmentAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentAssignmentStatus status) {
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

    public boolean canMoveTo(CommitmentAssignmentStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CommitmentAssignmentStatus.READY || next == CommitmentAssignmentStatus.DRAINING;
            }
            case WARMING -> {
                return next == CommitmentAssignmentStatus.READY || next == CommitmentAssignmentStatus.DRAINING;
            }
            case READY -> {
                return next == CommitmentAssignmentStatus.STOPPED;
            }
            case DRAINING -> {
                return next == CommitmentAssignmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedLoad() {
        return Math.round(((double) durationMinutes - interestRate) * 100.0) / 100.0;
    }

    public CommitmentAssignment copy() {
        return new CommitmentAssignment(
                code,
                label,
                approvalLimit,
                durationMinutes,
                interestRate,
                principal,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
