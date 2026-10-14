package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.text.Text;

/** One fallback distribution variance, with what the planners need to act on it. */
public final class FallbackDistributionVariance {
    private final String code;
    private final String name;
    private final boolean approved;
    private final double score;
    private int endsAt;
    private final double budget;
    private final String description;
    private final double floorValue;
    private FallbackDistributionVarianceStatus status;

    public FallbackDistributionVariance(
            String code,
            String name,
            boolean approved,
            double score,
            int endsAt,
            double budget,
            String description,
            double floorValue,
            FallbackDistributionVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.score = score;
        this.endsAt = endsAt;
        this.budget = budget;
        this.description = description;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getScore() {
        return score;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getBudget() {
        return budget;
    }

    public String getDescription() {
        return description;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public FallbackDistributionVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackDistributionVarianceStatus status) {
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

    public boolean canMoveTo(FallbackDistributionVarianceStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == FallbackDistributionVarianceStatus.DRAINING;
            }
            case DRAINING -> {
                return next == FallbackDistributionVarianceStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FallbackDistributionVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback distribution variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveValue() {
        return Math.round((double) endsAt * budget * 100.0) / 100.0;
    }

    public FallbackDistributionVariance copy() {
        return new FallbackDistributionVariance(
                code,
                name,
                approved,
                score,
                endsAt,
                budget,
                description,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
