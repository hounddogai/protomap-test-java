package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.text.Text;

/** One weighted plan version tier, with what the planners need to act on it. */
public final class WeightedPlanVersionTier {
    private String code;
    private final String title;
    private String country;
    private final double ratio;
    private int attempts;
    private WeightedPlanVersionTierStatus status;

    public WeightedPlanVersionTier(
            String code,
            String title,
            String country,
            double ratio,
            int attempts,
            WeightedPlanVersionTierStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.ratio = ratio;
        this.attempts = attempts;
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

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getRatio() {
        return ratio;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public WeightedPlanVersionTierStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPlanVersionTierStatus status) {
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

    public boolean canMoveTo(WeightedPlanVersionTierStatus next) {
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
                return next == WeightedPlanVersionTierStatus.REOPENED || next == WeightedPlanVersionTierStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == WeightedPlanVersionTierStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == WeightedPlanVersionTierStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(WeightedPlanVersionTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted plan version tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveLoad() {
        return Math.round(((double) attempts - ratio) * 100.0) / 100.0;
    }

    public WeightedPlanVersionTier copy() {
        return new WeightedPlanVersionTier(code, title, country, ratio, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
