package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.text.Text;

/** One approval chain plan, with what the planners need to act on it. */
public final class ApprovalChainPlan {
    private String code;
    private final String title;
    private final int sequence;
    private final String glAccount;
    private String reviewer;
    private final int attempts;
    private final String unit;
    private final String entityCode;
    private final int retries;
    private ApprovalChainPlanStatus status;

    public ApprovalChainPlan(
            String code,
            String title,
            int sequence,
            String glAccount,
            String reviewer,
            int attempts,
            String unit,
            String entityCode,
            int retries,
            ApprovalChainPlanStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.glAccount = glAccount;
        this.reviewer = reviewer;
        this.attempts = attempts;
        this.unit = unit;
        this.entityCode = entityCode;
        this.retries = retries;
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

    public int getSequence() {
        return sequence;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getUnit() {
        return unit;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getRetries() {
        return retries;
    }

    public ApprovalChainPlanStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainPlanStatus status) {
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

    public boolean canMoveTo(ApprovalChainPlanStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ApprovalChainPlanStatus.SUSPENDED || next == ApprovalChainPlanStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == ApprovalChainPlanStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveValue() {
        return Math.round(((double) retries - (double) attempts) * 100.0) / 100.0;
    }

    public ApprovalChainPlan copy() {
        return new ApprovalChainPlan(
                code,
                title,
                sequence,
                glAccount,
                reviewer,
                attempts,
                unit,
                entityCode,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
