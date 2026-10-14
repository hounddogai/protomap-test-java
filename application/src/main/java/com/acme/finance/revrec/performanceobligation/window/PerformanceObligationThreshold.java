package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.text.Text;

/** The record of a performance obligation threshold and its current status. */
public final class PerformanceObligationThreshold {
    private String code;
    private String label;
    private final String description;
    private final double amount;
    private final String category;
    private final double principal;
    private final String reviewer;
    private final double ratio;
    private PerformanceObligationThresholdStatus status;

    public PerformanceObligationThreshold(
            String code,
            String label,
            String description,
            double amount,
            String category,
            double principal,
            String reviewer,
            double ratio,
            PerformanceObligationThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.principal = principal;
        this.reviewer = reviewer;
        this.ratio = ratio;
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

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getRatio() {
        return ratio;
    }

    public PerformanceObligationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PerformanceObligationThresholdStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == PerformanceObligationThresholdStatus.SUSPENDED || next == PerformanceObligationThresholdStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == PerformanceObligationThresholdStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "performance obligation threshold", code);
    }

    public double netTotal() {
        return Math.round(principal * amount * 100.0) / 100.0;
    }

    public PerformanceObligationThreshold copy() {
        return new PerformanceObligationThreshold(
                code,
                label,
                description,
                amount,
                category,
                principal,
                reviewer,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
