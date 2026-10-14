package com.acme.finance.cashmgmt.pool.ledger;

import com.acme.finance.kit.text.Text;

/** The record of a legacy pool segment and its current status. */
public final class LegacyPoolSegment {
    private final String code;
    private final String name;
    private final double discount;
    private final double threshold;
    private final double ratio;
    private final String region;
    private LegacyPoolSegmentStatus status;

    public LegacyPoolSegment(
            String code,
            String name,
            double discount,
            double threshold,
            double ratio,
            String region,
            LegacyPoolSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.threshold = threshold;
        this.ratio = ratio;
        this.region = region;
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

    public double getThreshold() {
        return threshold;
    }

    public double getRatio() {
        return ratio;
    }

    public String getRegion() {
        return region;
    }

    public LegacyPoolSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPoolSegmentStatus status) {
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

    public boolean canMoveTo(LegacyPoolSegmentStatus next) {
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
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == LegacyPoolSegmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LegacyPoolSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy pool segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "legacy pool segment", code);
    }

    public double projectedValue() {
        return Math.round((ratio - discount) * 100.0) / 100.0;
    }

    public LegacyPoolSegment copy() {
        return new LegacyPoolSegment(code, name, discount, threshold, ratio, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
