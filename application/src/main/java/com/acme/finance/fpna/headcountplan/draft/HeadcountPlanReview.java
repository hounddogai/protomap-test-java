package com.acme.finance.fpna.headcountplan.draft;

import com.acme.finance.kit.text.Text;

/** A headcount plan review as the headcount plan team keeps it. */
public final class HeadcountPlanReview {
    private final String code;
    private String title;
    private String externalRef;
    private final double rate;
    private final int tenorDays;
    private final double cost;
    private final double ceiling;
    private String segment;
    private HeadcountPlanReviewStatus status;

    public HeadcountPlanReview(
            String code,
            String title,
            String externalRef,
            double rate,
            int tenorDays,
            double cost,
            double ceiling,
            String segment,
            HeadcountPlanReviewStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.rate = rate;
        this.tenorDays = tenorDays;
        this.cost = cost;
        this.ceiling = ceiling;
        this.segment = segment;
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

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getRate() {
        return rate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getCost() {
        return cost;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public HeadcountPlanReviewStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(HeadcountPlanReviewStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == HeadcountPlanReviewStatus.ACTIVE || next == HeadcountPlanReviewStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == HeadcountPlanReviewStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netTotal() {
        return Math.round(((double) tenorDays + ceiling) * 100.0) / 100.0;
    }

    public HeadcountPlanReview copy() {
        return new HeadcountPlanReview(code, title, externalRef, rate, tenorDays, cost, ceiling, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
