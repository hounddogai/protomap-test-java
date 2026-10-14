package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.kit.text.Text;

/** A fallback right of use segment. Its code is unique within a tenant. */
public final class FallbackRightOfUseSegment {
    private final String code;
    private String name;
    private String label;
    private final double fxRate;
    private final double minimum;
    private final String region;
    private final double score;
    private FallbackRightOfUseSegmentStatus status;

    public FallbackRightOfUseSegment(
            String code,
            String name,
            String label,
            double fxRate,
            double minimum,
            String region,
            double score,
            FallbackRightOfUseSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.fxRate = fxRate;
        this.minimum = minimum;
        this.region = region;
        this.score = score;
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

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getRegion() {
        return region;
    }

    public double getScore() {
        return score;
    }

    public FallbackRightOfUseSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackRightOfUseSegmentStatus status) {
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

    public boolean canMoveTo(FallbackRightOfUseSegmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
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
                return next == FallbackRightOfUseSegmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FallbackRightOfUseSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback right of use segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedValue() {
        return Math.round((fxRate + minimum) * 100.0) / 100.0;
    }

    public FallbackRightOfUseSegment copy() {
        return new FallbackRightOfUseSegment(code, name, label, fxRate, minimum, region, score, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
