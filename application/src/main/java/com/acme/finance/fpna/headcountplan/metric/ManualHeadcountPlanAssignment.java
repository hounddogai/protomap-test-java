package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.text.Text;

/** One manual headcount plan assignment, with what the planners need to act on it. */
public final class ManualHeadcountPlanAssignment {
    private final String code;
    private final String label;
    private int updatedAt;
    private final double approvalLimit;
    private final double exposure;
    private final int priority;
    private final double ratio;
    private final double margin;
    private final int attempts;
    private ManualHeadcountPlanAssignmentStatus status;

    public ManualHeadcountPlanAssignment(
            String code,
            String label,
            int updatedAt,
            double approvalLimit,
            double exposure,
            int priority,
            double ratio,
            double margin,
            int attempts,
            ManualHeadcountPlanAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.approvalLimit = approvalLimit;
        this.exposure = exposure;
        this.priority = priority;
        this.ratio = ratio;
        this.margin = margin;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getExposure() {
        return exposure;
    }

    public int getPriority() {
        return priority;
    }

    public double getRatio() {
        return ratio;
    }

    public double getMargin() {
        return margin;
    }

    public int getAttempts() {
        return attempts;
    }

    public ManualHeadcountPlanAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ManualHeadcountPlanAssignmentStatus status) {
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

    public boolean canMoveTo(ManualHeadcountPlanAssignmentStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ManualHeadcountPlanAssignmentStatus.REOPENED || next == ManualHeadcountPlanAssignmentStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ManualHeadcountPlanAssignmentStatus.REOPENED;
            }
            case REOPENED -> {
                return next == ManualHeadcountPlanAssignmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(ManualHeadcountPlanAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual headcount plan assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedLoad() {
        return Math.round((exposure + (double) updatedAt) * 100.0) / 100.0;
    }

    public ManualHeadcountPlanAssignment copy() {
        return new ManualHeadcountPlanAssignment(
                code,
                label,
                updatedAt,
                approvalLimit,
                exposure,
                priority,
                ratio,
                margin,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
