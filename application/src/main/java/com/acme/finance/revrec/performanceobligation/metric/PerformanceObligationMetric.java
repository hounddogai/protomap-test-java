package com.acme.finance.revrec.performanceobligation.metric;

import com.acme.finance.kit.text.Text;

/** One performance obligation metric, with what the planners need to act on it. */
public final class PerformanceObligationMetric {
    private String code;
    private final String title;
    private double budget;
    private int windowDays;
    private final double exposure;
    private final int capacity;
    private PerformanceObligationMetricStatus status;

    public PerformanceObligationMetric(
            String code,
            String title,
            double budget,
            int windowDays,
            double exposure,
            int capacity,
            PerformanceObligationMetricStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.windowDays = windowDays;
        this.exposure = exposure;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getExposure() {
        return exposure;
    }

    public int getCapacity() {
        return capacity;
    }

    public PerformanceObligationMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationMetricStatus status) {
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

    public boolean canMoveTo(PerformanceObligationMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PerformanceObligationMetricStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == PerformanceObligationMetricStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PerformanceObligationMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "performance obligation metric", code);
    }

    public double weightedExposure() {
        return Math.round(((double) windowDays + budget) * 100.0) / 100.0;
    }

    public PerformanceObligationMetric copy() {
        return new PerformanceObligationMetric(code, title, budget, windowDays, exposure, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
