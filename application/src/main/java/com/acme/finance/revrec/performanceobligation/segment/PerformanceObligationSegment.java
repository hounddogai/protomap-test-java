package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.text.Text;

/** A performance obligation segment. Its code is unique within a tenant. */
public final class PerformanceObligationSegment {
    private final String code;
    private final String label;
    private final double rate;
    private final String fiscalPeriod;
    private final String reviewer;
    private int endsAt;
    private PerformanceObligationSegmentStatus status;

    public PerformanceObligationSegment(
            String code,
            String label,
            double rate,
            String fiscalPeriod,
            String reviewer,
            int endsAt,
            PerformanceObligationSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.fiscalPeriod = fiscalPeriod;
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

    public double getRate() {
        return rate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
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

    public PerformanceObligationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PerformanceObligationSegmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == PerformanceObligationSegmentStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == PerformanceObligationSegmentStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "performance obligation segment", code);
    }

    public double weightedValue() {
        return Math.round(((double) endsAt - rate) * 100.0) / 100.0;
    }

    public PerformanceObligationSegment copy() {
        return new PerformanceObligationSegment(code, label, rate, fiscalPeriod, reviewer, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
