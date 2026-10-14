package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.text.Text;

/** A filing review. Its code is unique within a tenant. */
public final class FilingReview {
    private final String code;
    private final String label;
    private final double minimum;
    private final String externalRef;
    private final String region;
    private final String country;
    private final String ownerId;
    private int updatedAt;
    private final double threshold;
    private final int sequence;
    private final double rate;
    private FilingReviewStatus status;

    public FilingReview(
            String code,
            String label,
            double minimum,
            String externalRef,
            String region,
            String country,
            String ownerId,
            int updatedAt,
            double threshold,
            int sequence,
            double rate,
            FilingReviewStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.externalRef = externalRef;
        this.region = region;
        this.country = country;
        this.ownerId = ownerId;
        this.updatedAt = updatedAt;
        this.threshold = threshold;
        this.sequence = sequence;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getRegion() {
        return region;
    }

    public String getCountry() {
        return country;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getSequence() {
        return sequence;
    }

    public double getRate() {
        return rate;
    }

    public FilingReviewStatus getStatus() {
        return status;
    }

    public void setStatus(FilingReviewStatus status) {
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

    public boolean canMoveTo(FilingReviewStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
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
                return next == FilingReviewStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FilingReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "filing review", code);
    }

    public double adjustedVolume() {
        return Math.round((double) updatedAt * rate * 100.0) / 100.0;
    }

    public FilingReview copy() {
        return new FilingReview(
                code,
                label,
                minimum,
                externalRef,
                region,
                country,
                ownerId,
                updatedAt,
                threshold,
                sequence,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
