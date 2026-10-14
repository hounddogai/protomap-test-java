package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.text.Text;

/** A accrual baseline. Its code is unique within a tenant. */
public final class AccrualBaseline {
    private String code;
    private final String name;
    private final double rate;
    private final double score;
    private final int batchSize;
    private String region;
    private String segment;
    private final double maximum;
    private final String title;
    private final String entityCode;
    private AccrualBaselineStatus status;

    public AccrualBaseline(
            String code,
            String name,
            double rate,
            double score,
            int batchSize,
            String region,
            String segment,
            double maximum,
            String title,
            String entityCode,
            AccrualBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.score = score;
        this.batchSize = batchSize;
        this.region = region;
        this.segment = segment;
        this.maximum = maximum;
        this.title = title;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public double getRate() {
        return rate;
    }

    public double getScore() {
        return score;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getTitle() {
        return title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public AccrualBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualBaselineStatus status) {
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

    public boolean canMoveTo(AccrualBaselineStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AccrualBaselineStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                return next == AccrualBaselineStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == AccrualBaselineStatus.COMPLETED || next == AccrualBaselineStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AccrualBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedLoad() {
        return Math.round((double) batchSize * maximum * 100.0) / 100.0;
    }

    public AccrualBaseline copy() {
        return new AccrualBaseline(
                code,
                name,
                rate,
                score,
                batchSize,
                region,
                segment,
                maximum,
                title,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
