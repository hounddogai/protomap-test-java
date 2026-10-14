package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.text.Text;

/** A adaptive headcount plan adjustment. Its code is unique within a tenant. */
public final class AdaptiveHeadcountPlanAdjustment {
    private final String code;
    private final String name;
    private final String country;
    private final double score;
    private final int valueDate;
    private AdaptiveHeadcountPlanAdjustmentStatus status;

    public AdaptiveHeadcountPlanAdjustment(
            String code,
            String name,
            String country,
            double score,
            int valueDate,
            AdaptiveHeadcountPlanAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.score = score;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public double getScore() {
        return score;
    }

    public int getValueDate() {
        return valueDate;
    }

    public AdaptiveHeadcountPlanAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveHeadcountPlanAdjustmentStatus status) {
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

    public boolean canMoveTo(AdaptiveHeadcountPlanAdjustmentStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AdaptiveHeadcountPlanAdjustmentStatus.IN_REVIEW || next == AdaptiveHeadcountPlanAdjustmentStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == AdaptiveHeadcountPlanAdjustmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveHeadcountPlanAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive headcount plan adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "adaptive headcount plan adjustment", code);
    }

    public double netValue() {
        return Math.round(((double) valueDate + score) * 100.0) / 100.0;
    }

    public AdaptiveHeadcountPlanAdjustment copy() {
        return new AdaptiveHeadcountPlanAdjustment(code, name, country, score, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
