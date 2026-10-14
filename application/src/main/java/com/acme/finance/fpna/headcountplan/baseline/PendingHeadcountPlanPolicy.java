package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.text.Text;

/** One pending headcount plan policy, with what the planners need to act on it. */
public final class PendingHeadcountPlanPolicy {
    private final String code;
    private final String title;
    private final String timezone;
    private final String category;
    private final double threshold;
    private PendingHeadcountPlanPolicyStatus status;

    public PendingHeadcountPlanPolicy(
            String code,
            String title,
            String timezone,
            String category,
            double threshold,
            PendingHeadcountPlanPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.timezone = timezone;
        this.category = category;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getCategory() {
        return category;
    }

    public double getThreshold() {
        return threshold;
    }

    public PendingHeadcountPlanPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PendingHeadcountPlanPolicyStatus status) {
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

    public boolean canMoveTo(PendingHeadcountPlanPolicyStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PendingHeadcountPlanPolicyStatus.IN_REVIEW || next == PendingHeadcountPlanPolicyStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == PendingHeadcountPlanPolicyStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PendingHeadcountPlanPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending headcount plan policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pending headcount plan policy", code);
    }

    public double measuredValue() {
        return threshold;
    }

    public PendingHeadcountPlanPolicy copy() {
        return new PendingHeadcountPlanPolicy(code, title, timezone, category, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
