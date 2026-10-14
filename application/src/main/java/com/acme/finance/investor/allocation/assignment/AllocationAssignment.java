package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.text.Text;

/** One allocation assignment, with what the planners need to act on it. */
public final class AllocationAssignment {
    private String code;
    private final String title;
    private final String name;
    private double approvalLimit;
    private int graceDays;
    private String description;
    private final String currency;
    private final double principal;
    private AllocationAssignmentStatus status;

    public AllocationAssignment(
            String code,
            String title,
            String name,
            double approvalLimit,
            int graceDays,
            String description,
            String currency,
            double principal,
            AllocationAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.graceDays = graceDays;
        this.description = description;
        this.currency = currency;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCurrency() {
        return currency;
    }

    public double getPrincipal() {
        return principal;
    }

    public AllocationAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationAssignmentStatus status) {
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

    public boolean canMoveTo(AllocationAssignmentStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AllocationAssignmentStatus.RESOLVED || next == AllocationAssignmentStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == AllocationAssignmentStatus.RESOLVED || next == AllocationAssignmentStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == AllocationAssignmentStatus.REOPENED || next == AllocationAssignmentStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == AllocationAssignmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AllocationAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "allocation assignment", code);
    }

    public double projectedTotal() {
        return Math.round(((double) graceDays + principal) * 100.0) / 100.0;
    }

    public AllocationAssignment copy() {
        return new AllocationAssignment(
                code,
                title,
                name,
                approvalLimit,
                graceDays,
                description,
                currency,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
