package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.text.Text;

/** One adaptive performance obligation policy, with what the planners need to act on it. */
public final class AdaptivePerformanceObligationPolicy {
    private String code;
    private String label;
    private final double maximum;
    private final double weight;
    private final String unit;
    private int createdAt;
    private String region;
    private final double threshold;
    private AdaptivePerformanceObligationPolicyStatus status;

    public AdaptivePerformanceObligationPolicy(
            String code,
            String label,
            double maximum,
            double weight,
            String unit,
            int createdAt,
            String region,
            double threshold,
            AdaptivePerformanceObligationPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.weight = weight;
        this.unit = unit;
        this.createdAt = createdAt;
        this.region = region;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getWeight() {
        return weight;
    }

    public String getUnit() {
        return unit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getThreshold() {
        return threshold;
    }

    public AdaptivePerformanceObligationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptivePerformanceObligationPolicyStatus status) {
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

    public boolean canMoveTo(AdaptivePerformanceObligationPolicyStatus next) {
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
                return next == AdaptivePerformanceObligationPolicyStatus.PUBLISHED || next == AdaptivePerformanceObligationPolicyStatus.RETIRED;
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

    public void moveTo(AdaptivePerformanceObligationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive performance obligation policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedLoad() {
        return Math.round(maximum * weight * 100.0) / 100.0;
    }

    public AdaptivePerformanceObligationPolicy copy() {
        return new AdaptivePerformanceObligationPolicy(
                code,
                label,
                maximum,
                weight,
                unit,
                createdAt,
                region,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
