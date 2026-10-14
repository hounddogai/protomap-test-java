package com.acme.finance.revrec.performanceobligation.ledger;

import com.acme.finance.kit.text.Text;

/** The record of a performance obligation adjustment and its current status. */
public final class PerformanceObligationAdjustment {
    private String code;
    private String label;
    private String reviewer;
    private final int windowDays;
    private int createdAt;
    private String segment;
    private double budget;
    private PerformanceObligationAdjustmentStatus status;

    public PerformanceObligationAdjustment(
            String code,
            String label,
            String reviewer,
            int windowDays,
            int createdAt,
            String segment,
            double budget,
            PerformanceObligationAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.reviewer = reviewer;
        this.windowDays = windowDays;
        this.createdAt = createdAt;
        this.segment = segment;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public PerformanceObligationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationAdjustmentStatus status) {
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

    public boolean canMoveTo(PerformanceObligationAdjustmentStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PerformanceObligationAdjustmentStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PerformanceObligationAdjustmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "performance obligation adjustment", code);
    }

    public double weightedVolume() {
        return Math.round(((double) windowDays - (double) createdAt) * 100.0) / 100.0;
    }

    public PerformanceObligationAdjustment copy() {
        return new PerformanceObligationAdjustment(
                code,
                label,
                reviewer,
                windowDays,
                createdAt,
                segment,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
