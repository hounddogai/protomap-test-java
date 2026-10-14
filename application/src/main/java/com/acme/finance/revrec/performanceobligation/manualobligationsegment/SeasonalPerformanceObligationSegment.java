package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

import com.acme.finance.kit.text.Text;

/** A seasonal performance obligation segment. Its code is unique within a tenant. */
public final class SeasonalPerformanceObligationSegment {
    private final String code;
    private final String label;
    private int startsAt;
    private final String region;
    private final boolean pinned;
    private final String externalRef;
    private final String fiscalPeriod;
    private final double minimum;
    private SeasonalPerformanceObligationSegmentStatus status;

    public SeasonalPerformanceObligationSegment(
            String code,
            String label,
            int startsAt,
            String region,
            boolean pinned,
            String externalRef,
            String fiscalPeriod,
            double minimum,
            SeasonalPerformanceObligationSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.startsAt = startsAt;
        this.region = region;
        this.pinned = pinned;
        this.externalRef = externalRef;
        this.fiscalPeriod = fiscalPeriod;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getRegion() {
        return region;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getMinimum() {
        return minimum;
    }

    public SeasonalPerformanceObligationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalPerformanceObligationSegmentStatus status) {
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

    public boolean canMoveTo(SeasonalPerformanceObligationSegmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == SeasonalPerformanceObligationSegmentStatus.REOPENED || next == SeasonalPerformanceObligationSegmentStatus.ARCHIVED;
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
                return next == SeasonalPerformanceObligationSegmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalPerformanceObligationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal performance obligation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round(((double) startsAt - minimum) * 100.0) / 100.0;
    }

    public SeasonalPerformanceObligationSegment copy() {
        return new SeasonalPerformanceObligationSegment(
                code,
                label,
                startsAt,
                region,
                pinned,
                externalRef,
                fiscalPeriod,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
