package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.text.Text;

/** One fallback remeasurement digest, with what the planners need to act on it. */
public final class FallbackRemeasurementDigest {
    private final String code;
    private final String label;
    private final String source;
    private String country;
    private final int priority;
    private double interestRate;
    private double ceiling;
    private final String reviewer;
    private int endsAt;
    private FallbackRemeasurementDigestStatus status;

    public FallbackRemeasurementDigest(
            String code,
            String label,
            String source,
            String country,
            int priority,
            double interestRate,
            double ceiling,
            String reviewer,
            int endsAt,
            FallbackRemeasurementDigestStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.country = country;
        this.priority = priority;
        this.interestRate = interestRate;
        this.ceiling = ceiling;
        this.reviewer = reviewer;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getPriority() {
        return priority;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public FallbackRemeasurementDigestStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackRemeasurementDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackRemeasurementDigestStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FallbackRemeasurementDigestStatus.COMPLETED || next == FallbackRemeasurementDigestStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackRemeasurementDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback remeasurement digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netValue() {
        return Math.round(((double) endsAt + (double) priority) * 100.0) / 100.0;
    }

    public FallbackRemeasurementDigest copy() {
        return new FallbackRemeasurementDigest(
                code,
                label,
                source,
                country,
                priority,
                interestRate,
                ceiling,
                reviewer,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
