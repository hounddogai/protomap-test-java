package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.text.Text;

/** One plan version milestone, with what the planners need to act on it. */
public final class PlanVersionMilestone {
    private final String code;
    private final String title;
    private final double discount;
    private final int capacity;
    private final String externalRef;
    private final double maximum;
    private final double approvalLimit;
    private int startsAt;
    private final String reviewer;
    private PlanVersionMilestoneStatus status;

    public PlanVersionMilestone(
            String code,
            String title,
            double discount,
            int capacity,
            String externalRef,
            double maximum,
            double approvalLimit,
            int startsAt,
            String reviewer,
            PlanVersionMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.capacity = capacity;
        this.externalRef = externalRef;
        this.maximum = maximum;
        this.approvalLimit = approvalLimit;
        this.startsAt = startsAt;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getDiscount() {
        return discount;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public PlanVersionMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionMilestoneStatus status) {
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

    public boolean canMoveTo(PlanVersionMilestoneStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == PlanVersionMilestoneStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedExposure() {
        return Math.round((discount - approvalLimit) * 100.0) / 100.0;
    }

    public PlanVersionMilestone copy() {
        return new PlanVersionMilestone(
                code,
                title,
                discount,
                capacity,
                externalRef,
                maximum,
                approvalLimit,
                startsAt,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
