package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.text.Text;

/** A capped plan version variance. Its code is unique within a tenant. */
public final class CappedPlanVersionVariance {
    private final String code;
    private final String label;
    private final int graceDays;
    private final double ratio;
    private final String region;
    private final boolean archived;
    private final double threshold;
    private CappedPlanVersionVarianceStatus status;

    public CappedPlanVersionVariance(
            String code,
            String label,
            int graceDays,
            double ratio,
            String region,
            boolean archived,
            double threshold,
            CappedPlanVersionVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.ratio = ratio;
        this.region = region;
        this.archived = archived;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getRatio() {
        return ratio;
    }

    public String getRegion() {
        return region;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getThreshold() {
        return threshold;
    }

    public CappedPlanVersionVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(CappedPlanVersionVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedPlanVersionVarianceStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CappedPlanVersionVarianceStatus.REOPENED || next == CappedPlanVersionVarianceStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedPlanVersionVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped plan version variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped plan version variance", code);
    }

    public double adjustedLoad() {
        return Math.round((threshold + ratio) * 100.0) / 100.0;
    }

    public CappedPlanVersionVariance copy() {
        return new CappedPlanVersionVariance(code, label, graceDays, ratio, region, archived, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
