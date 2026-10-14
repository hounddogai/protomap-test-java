package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.text.Text;

/** The record of a weighted submission assignment and its current status. */
public final class WeightedSubmissionAssignment {
    private final String code;
    private final String name;
    private final String entityCode;
    private final String phone;
    private int startsAt;
    private final double approvalLimit;
    private final double amount;
    private final boolean visible;
    private WeightedSubmissionAssignmentStatus status;

    public WeightedSubmissionAssignment(
            String code,
            String name,
            String entityCode,
            String phone,
            int startsAt,
            double approvalLimit,
            double amount,
            boolean visible,
            WeightedSubmissionAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.phone = phone;
        this.startsAt = startsAt;
        this.approvalLimit = approvalLimit;
        this.amount = amount;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getPhone() {
        return phone;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getAmount() {
        return amount;
    }

    public boolean isVisible() {
        return visible;
    }

    public WeightedSubmissionAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedSubmissionAssignmentStatus status) {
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

    public boolean canMoveTo(WeightedSubmissionAssignmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == WeightedSubmissionAssignmentStatus.SUSPENDED || next == WeightedSubmissionAssignmentStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedSubmissionAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted submission assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "weighted submission assignment", code);
    }

    public double weightedTotal() {
        return Math.round((approvalLimit - (double) startsAt) * 100.0) / 100.0;
    }

    public WeightedSubmissionAssignment copy() {
        return new WeightedSubmissionAssignment(
                code,
                name,
                entityCode,
                phone,
                startsAt,
                approvalLimit,
                amount,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
