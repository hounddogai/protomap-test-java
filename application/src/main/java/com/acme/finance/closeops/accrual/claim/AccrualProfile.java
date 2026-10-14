package com.acme.finance.closeops.accrual.claim;

import com.acme.finance.kit.text.Text;

/** One accrual profile, with what the planners need to act on it. */
public final class AccrualProfile {
    private final String code;
    private final String name;
    private final String category;
    private final double ratio;
    private int startsAt;
    private final double threshold;
    private final double approvalLimit;
    private AccrualProfileStatus status;

    public AccrualProfile(
            String code,
            String name,
            String category,
            double ratio,
            int startsAt,
            double threshold,
            double approvalLimit,
            AccrualProfileStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.ratio = ratio;
        this.startsAt = startsAt;
        this.threshold = threshold;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getRatio() {
        return ratio;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public AccrualProfileStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AccrualProfileStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AccrualProfileStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == AccrualProfileStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AccrualProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedLoad() {
        return Math.round(((double) startsAt - threshold) * 100.0) / 100.0;
    }

    public AccrualProfile copy() {
        return new AccrualProfile(code, name, category, ratio, startsAt, threshold, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
