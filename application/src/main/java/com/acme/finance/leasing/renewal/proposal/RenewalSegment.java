package com.acme.finance.leasing.renewal.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a renewal segment and its current status. */
public final class RenewalSegment {
    private String code;
    private String title;
    private final double threshold;
    private final boolean approved;
    private final int limit;
    private int windowDays;
    private RenewalSegmentStatus status;

    public RenewalSegment(
            String code,
            String title,
            double threshold,
            boolean approved,
            int limit,
            int windowDays,
            RenewalSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.approved = approved;
        this.limit = limit;
        this.windowDays = windowDays;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getThreshold() {
        return threshold;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getLimit() {
        return limit;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public RenewalSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalSegmentStatus status) {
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

    public boolean canMoveTo(RenewalSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RenewalSegmentStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == RenewalSegmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RenewalSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "renewal segment", code);
    }

    public double weightedVolume() {
        return Math.round((threshold + (double) limit) * 100.0) / 100.0;
    }

    public RenewalSegment copy() {
        return new RenewalSegment(code, title, threshold, approved, limit, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
