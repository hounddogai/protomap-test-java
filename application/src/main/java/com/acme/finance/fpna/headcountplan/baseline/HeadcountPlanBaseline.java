package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.text.Text;

/** A headcount plan baseline. Its code is unique within a tenant. */
public final class HeadcountPlanBaseline {
    private final String code;
    private final String label;
    private final String segment;
    private final double floorValue;
    private int startsAt;
    private final String category;
    private final int expiresAt;
    private final String currency;
    private final double exposure;
    private HeadcountPlanBaselineStatus status;

    public HeadcountPlanBaseline(
            String code,
            String label,
            String segment,
            double floorValue,
            int startsAt,
            String category,
            int expiresAt,
            String currency,
            double exposure,
            HeadcountPlanBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.floorValue = floorValue;
        this.startsAt = startsAt;
        this.category = category;
        this.expiresAt = expiresAt;
        this.currency = currency;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSegment() {
        return segment;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCategory() {
        return category;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public String getCurrency() {
        return currency;
    }

    public double getExposure() {
        return exposure;
    }

    public HeadcountPlanBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanBaselineStatus status) {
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

    public boolean canMoveTo(HeadcountPlanBaselineStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == HeadcountPlanBaselineStatus.REOPENED || next == HeadcountPlanBaselineStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == HeadcountPlanBaselineStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netTotal() {
        return Math.round((exposure + floorValue) * 100.0) / 100.0;
    }

    public HeadcountPlanBaseline copy() {
        return new HeadcountPlanBaseline(
                code,
                label,
                segment,
                floorValue,
                startsAt,
                category,
                expiresAt,
                currency,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
