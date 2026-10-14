package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.text.Text;

/** A performance obligation review. Its code is unique within a tenant. */
public final class PerformanceObligationReview {
    private String code;
    private String name;
    private int valueDate;
    private final double minimum;
    private double score;
    private String entityCode;
    private final double ceiling;
    private PerformanceObligationReviewStatus status;

    public PerformanceObligationReview(
            String code,
            String name,
            int valueDate,
            double minimum,
            double score,
            String entityCode,
            double ceiling,
            PerformanceObligationReviewStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.minimum = minimum;
        this.score = score;
        this.entityCode = entityCode;
        this.ceiling = ceiling;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getCeiling() {
        return ceiling;
    }

    public PerformanceObligationReviewStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PerformanceObligationReviewStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PerformanceObligationReviewStatus.WARMING || next == PerformanceObligationReviewStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PerformanceObligationReviewStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round(((double) valueDate + score) * 100.0) / 100.0;
    }

    public PerformanceObligationReview copy() {
        return new PerformanceObligationReview(code, name, valueDate, minimum, score, entityCode, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
