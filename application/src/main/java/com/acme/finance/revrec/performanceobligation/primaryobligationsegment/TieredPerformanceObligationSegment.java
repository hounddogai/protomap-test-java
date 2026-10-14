package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.text.Text;

/** A tiered performance obligation segment as the performance obligation team keeps it. */
public final class TieredPerformanceObligationSegment {
    private final String code;
    private final String name;
    private final String checksum;
    private double discount;
    private final int batchSize;
    private double principal;
    private double ceiling;
    private String segment;
    private final String fiscalPeriod;
    private final double threshold;
    private final String reviewer;
    private TieredPerformanceObligationSegmentStatus status;

    public TieredPerformanceObligationSegment(
            String code,
            String name,
            String checksum,
            double discount,
            int batchSize,
            double principal,
            double ceiling,
            String segment,
            String fiscalPeriod,
            double threshold,
            String reviewer,
            TieredPerformanceObligationSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.discount = discount;
        this.batchSize = batchSize;
        this.principal = principal;
        this.ceiling = ceiling;
        this.segment = segment;
        this.fiscalPeriod = fiscalPeriod;
        this.threshold = threshold;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getReviewer() {
        return reviewer;
    }

    public TieredPerformanceObligationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPerformanceObligationSegmentStatus status) {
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

    public boolean canMoveTo(TieredPerformanceObligationSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TieredPerformanceObligationSegmentStatus.SCHEDULED || next == TieredPerformanceObligationSegmentStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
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
                return next == TieredPerformanceObligationSegmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(TieredPerformanceObligationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered performance obligation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedValue() {
        return Math.round(threshold * discount * 100.0) / 100.0;
    }

    public TieredPerformanceObligationSegment copy() {
        return new TieredPerformanceObligationSegment(
                code,
                name,
                checksum,
                discount,
                batchSize,
                principal,
                ceiling,
                segment,
                fiscalPeriod,
                threshold,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
