package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One pending renewal review, with what the planners need to act on it. */
public final class PendingRenewalReview {
    private final String code;
    private String name;
    private final String source;
    private final String reviewer;
    private final String checksum;
    private final double score;
    private final String region;
    private final List<String> tags;
    private double interestRate;
    private final double maximum;
    private final String label;
    private PendingRenewalReviewStatus status;

    public PendingRenewalReview(
            String code,
            String name,
            String source,
            String reviewer,
            String checksum,
            double score,
            String region,
            List<String> tags,
            double interestRate,
            double maximum,
            String label,
            PendingRenewalReviewStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.reviewer = reviewer;
        this.checksum = checksum;
        this.score = score;
        this.region = region;
        this.tags = tags;
        this.interestRate = interestRate;
        this.maximum = maximum;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSource() {
        return source;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getScore() {
        return score;
    }

    public String getRegion() {
        return region;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getLabel() {
        return label;
    }

    public PendingRenewalReviewStatus getStatus() {
        return status;
    }

    public void setStatus(PendingRenewalReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingRenewalReviewStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PendingRenewalReviewStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingRenewalReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending renewal review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveExposure() {
        return Math.round(interestRate * maximum * 100.0) / 100.0;
    }

    public PendingRenewalReview copy() {
        return new PendingRenewalReview(
                code,
                name,
                source,
                reviewer,
                checksum,
                score,
                region,
                tags,
                interestRate,
                maximum,
                label,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
