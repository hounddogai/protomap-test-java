package com.acme.finance.regreport.submission.submissionrequest;

import com.acme.finance.kit.text.Text;

/** One adaptive submission threshold, with what the planners need to act on it. */
public final class AdaptiveSubmissionThreshold {
    private final String code;
    private final String name;
    private final double discount;
    private int retries;
    private final String summary;
    private int updatedAt;
    private final double floorValue;
    private AdaptiveSubmissionThresholdStatus status;

    public AdaptiveSubmissionThreshold(
            String code,
            String name,
            double discount,
            int retries,
            String summary,
            int updatedAt,
            double floorValue,
            AdaptiveSubmissionThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.retries = retries;
        this.summary = summary;
        this.updatedAt = updatedAt;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getSummary() {
        return summary;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public AdaptiveSubmissionThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveSubmissionThresholdStatus status) {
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

    public boolean canMoveTo(AdaptiveSubmissionThresholdStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == AdaptiveSubmissionThresholdStatus.PENDING || next == AdaptiveSubmissionThresholdStatus.ACTIVE;
            }
            case PENDING -> {
                return next == AdaptiveSubmissionThresholdStatus.ACTIVE || next == AdaptiveSubmissionThresholdStatus.CLOSED;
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveSubmissionThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive submission threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedExposure() {
        return Math.round((discount + (double) retries) * 100.0) / 100.0;
    }

    public AdaptiveSubmissionThreshold copy() {
        return new AdaptiveSubmissionThreshold(code, name, discount, retries, summary, updatedAt, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
