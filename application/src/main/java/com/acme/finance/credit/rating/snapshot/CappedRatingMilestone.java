package com.acme.finance.credit.rating.snapshot;

import com.acme.finance.kit.text.Text;

/** The record of a capped rating milestone and its current status. */
public final class CappedRatingMilestone {
    private final String code;
    private final String label;
    private final String costCenter;
    private final int priority;
    private final double approvalLimit;
    private final int batchSize;
    private final double principal;
    private final double score;
    private final int limit;
    private final String phone;
    private CappedRatingMilestoneStatus status;

    public CappedRatingMilestone(
            String code,
            String label,
            String costCenter,
            int priority,
            double approvalLimit,
            int batchSize,
            double principal,
            double score,
            int limit,
            String phone,
            CappedRatingMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.priority = priority;
        this.approvalLimit = approvalLimit;
        this.batchSize = batchSize;
        this.principal = principal;
        this.score = score;
        this.limit = limit;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getPriority() {
        return priority;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getScore() {
        return score;
    }

    public int getLimit() {
        return limit;
    }

    public String getPhone() {
        return phone;
    }

    public CappedRatingMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(CappedRatingMilestoneStatus status) {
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

    public boolean canMoveTo(CappedRatingMilestoneStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == CappedRatingMilestoneStatus.PUBLISHED;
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

    public void moveTo(CappedRatingMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped rating milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round((double) priority * principal * 100.0) / 100.0;
    }

    public CappedRatingMilestone copy() {
        return new CappedRatingMilestone(
                code,
                label,
                costCenter,
                priority,
                approvalLimit,
                batchSize,
                principal,
                score,
                limit,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
