package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.text.Text;

/** One headcount plan target, with what the planners need to act on it. */
public final class HeadcountPlanTarget {
    private String code;
    private final String title;
    private final double exposure;
    private final int batchSize;
    private final boolean approved;
    private final String region;
    private int valueDate;
    private int priority;
    private final double threshold;
    private final int limit;
    private HeadcountPlanTargetStatus status;

    public HeadcountPlanTarget(
            String code,
            String title,
            double exposure,
            int batchSize,
            boolean approved,
            String region,
            int valueDate,
            int priority,
            double threshold,
            int limit,
            HeadcountPlanTargetStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.batchSize = batchSize;
        this.approved = approved;
        this.region = region;
        this.valueDate = valueDate;
        this.priority = priority;
        this.threshold = threshold;
        this.limit = limit;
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

    public double getExposure() {
        return exposure;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getRegion() {
        return region;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getLimit() {
        return limit;
    }

    public HeadcountPlanTargetStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanTargetStatus status) {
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

    public boolean canMoveTo(HeadcountPlanTargetStatus next) {
        switch (status) {
            case CREATED -> {
                return next == HeadcountPlanTargetStatus.PUBLISHED || next == HeadcountPlanTargetStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == HeadcountPlanTargetStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == HeadcountPlanTargetStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedTotal() {
        return Math.round((double) valueDate * exposure * 100.0) / 100.0;
    }

    public HeadcountPlanTarget copy() {
        return new HeadcountPlanTarget(
                code,
                title,
                exposure,
                batchSize,
                approved,
                region,
                valueDate,
                priority,
                threshold,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
