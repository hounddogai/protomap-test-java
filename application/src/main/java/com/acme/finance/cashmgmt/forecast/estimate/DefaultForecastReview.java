package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.text.Text;

/** A default forecast review. Its code is unique within a tenant. */
public final class DefaultForecastReview {
    private final String code;
    private String title;
    private String externalRef;
    private double approvalLimit;
    private final int retries;
    private final int attempts;
    private double margin;
    private int expiresAt;
    private final int tenorDays;
    private final String source;
    private final int priority;
    private DefaultForecastReviewStatus status;

    public DefaultForecastReview(
            String code,
            String title,
            String externalRef,
            double approvalLimit,
            int retries,
            int attempts,
            double margin,
            int expiresAt,
            int tenorDays,
            String source,
            int priority,
            DefaultForecastReviewStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.approvalLimit = approvalLimit;
        this.retries = retries;
        this.attempts = attempts;
        this.margin = margin;
        this.expiresAt = expiresAt;
        this.tenorDays = tenorDays;
        this.source = source;
        this.priority = priority;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getRetries() {
        return retries;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getSource() {
        return source;
    }

    public int getPriority() {
        return priority;
    }

    public DefaultForecastReviewStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultForecastReviewStatus status) {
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

    public boolean canMoveTo(DefaultForecastReviewStatus next) {
        switch (status) {
            case CREATED -> {
                return next == DefaultForecastReviewStatus.PUBLISHED || next == DefaultForecastReviewStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == DefaultForecastReviewStatus.PUBLISHED || next == DefaultForecastReviewStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == DefaultForecastReviewStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DefaultForecastReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default forecast review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedValue() {
        return Math.round(((double) priority - (double) tenorDays) * 100.0) / 100.0;
    }

    public DefaultForecastReview copy() {
        return new DefaultForecastReview(
                code,
                title,
                externalRef,
                approvalLimit,
                retries,
                attempts,
                margin,
                expiresAt,
                tenorDays,
                source,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
