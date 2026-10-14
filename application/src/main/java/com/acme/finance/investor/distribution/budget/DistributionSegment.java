package com.acme.finance.investor.distribution.budget;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a distribution segment and its current status. */
public final class DistributionSegment {
    private String code;
    private final String title;
    private final List<String> tags;
    private int limit;
    private double interestRate;
    private final String externalRef;
    private DistributionSegmentStatus status;

    public DistributionSegment(
            String code,
            String title,
            List<String> tags,
            int limit,
            double interestRate,
            String externalRef,
            DistributionSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.tags = tags;
        this.limit = limit;
        this.interestRate = interestRate;
        this.externalRef = externalRef;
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

    public List<String> getTags() {
        return tags;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public DistributionSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionSegmentStatus status) {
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

    public boolean canMoveTo(DistributionSegmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == DistributionSegmentStatus.REVOKED;
            }
            case GRANTED -> {
                return next == DistributionSegmentStatus.REVOKED || next == DistributionSegmentStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == DistributionSegmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(DistributionSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedLoad() {
        return Math.round((interestRate + (double) limit) * 100.0) / 100.0;
    }

    public DistributionSegment copy() {
        return new DistributionSegment(code, title, tags, limit, interestRate, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
