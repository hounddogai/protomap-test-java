package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.text.Text;

/** The record of a liquidity metric and its current status. */
public final class LiquidityMetric {
    private final String code;
    private String name;
    private final double budget;
    private final String title;
    private final String summary;
    private final String unit;
    private final int durationMinutes;
    private final String invoiceRef;
    private final int tenorDays;
    private final int capacity;
    private final int attempts;
    private LiquidityMetricStatus status;

    public LiquidityMetric(
            String code,
            String name,
            double budget,
            String title,
            String summary,
            String unit,
            int durationMinutes,
            String invoiceRef,
            int tenorDays,
            int capacity,
            int attempts,
            LiquidityMetricStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.title = title;
        this.summary = summary;
        this.unit = unit;
        this.durationMinutes = durationMinutes;
        this.invoiceRef = invoiceRef;
        this.tenorDays = tenorDays;
        this.capacity = capacity;
        this.attempts = attempts;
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

    public double getBudget() {
        return budget;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public String getUnit() {
        return unit;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getAttempts() {
        return attempts;
    }

    public LiquidityMetricStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityMetricStatus status) {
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

    public boolean canMoveTo(LiquidityMetricStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LiquidityMetricStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "liquidity metric", code);
    }

    public double weightedTotal() {
        return Math.round(((double) attempts + budget) * 100.0) / 100.0;
    }

    public LiquidityMetric copy() {
        return new LiquidityMetric(
                code,
                name,
                budget,
                title,
                summary,
                unit,
                durationMinutes,
                invoiceRef,
                tenorDays,
                capacity,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
