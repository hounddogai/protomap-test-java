package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.text.Text;

/** A plan version score. Its code is unique within a tenant. */
public final class PlanVersionScore {
    private final String code;
    private final String label;
    private final double threshold;
    private int expiresAt;
    private final double discount;
    private final int priority;
    private final int limit;
    private final String segment;
    private final double cost;
    private final int graceDays;
    private PlanVersionScoreStatus status;

    public PlanVersionScore(
            String code,
            String label,
            double threshold,
            int expiresAt,
            double discount,
            int priority,
            int limit,
            String segment,
            double cost,
            int graceDays,
            PlanVersionScoreStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.expiresAt = expiresAt;
        this.discount = discount;
        this.priority = priority;
        this.limit = limit;
        this.segment = segment;
        this.cost = cost;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getDiscount() {
        return discount;
    }

    public int getPriority() {
        return priority;
    }

    public int getLimit() {
        return limit;
    }

    public String getSegment() {
        return segment;
    }

    public double getCost() {
        return cost;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public PlanVersionScoreStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionScoreStatus status) {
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

    public boolean canMoveTo(PlanVersionScoreStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == PlanVersionScoreStatus.RESOLVED || next == PlanVersionScoreStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == PlanVersionScoreStatus.REOPENED || next == PlanVersionScoreStatus.ARCHIVED;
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

    public void moveTo(PlanVersionScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "plan version score", code);
    }

    public double projectedVolume() {
        return Math.round((cost + discount) * 100.0) / 100.0;
    }

    public PlanVersionScore copy() {
        return new PlanVersionScore(
                code,
                label,
                threshold,
                expiresAt,
                discount,
                priority,
                limit,
                segment,
                cost,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
