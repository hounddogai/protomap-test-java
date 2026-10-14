package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.text.Text;

/** The record of a batched headcount plan review and its current status. */
public final class BatchedHeadcountPlanReview {
    private final String code;
    private String title;
    private final double floorValue;
    private int capacity;
    private final String timezone;
    private final int durationMinutes;
    private final double margin;
    private BatchedHeadcountPlanReviewStatus status;

    public BatchedHeadcountPlanReview(
            String code,
            String title,
            double floorValue,
            int capacity,
            String timezone,
            int durationMinutes,
            double margin,
            BatchedHeadcountPlanReviewStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.capacity = capacity;
        this.timezone = timezone;
        this.durationMinutes = durationMinutes;
        this.margin = margin;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getMargin() {
        return margin;
    }

    public BatchedHeadcountPlanReviewStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedHeadcountPlanReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedHeadcountPlanReviewStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == BatchedHeadcountPlanReviewStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(BatchedHeadcountPlanReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched headcount plan review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "batched headcount plan review", code);
    }

    public double effectiveValue() {
        return Math.round((margin + floorValue) * 100.0) / 100.0;
    }

    public BatchedHeadcountPlanReview copy() {
        return new BatchedHeadcountPlanReview(
                code,
                title,
                floorValue,
                capacity,
                timezone,
                durationMinutes,
                margin,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
