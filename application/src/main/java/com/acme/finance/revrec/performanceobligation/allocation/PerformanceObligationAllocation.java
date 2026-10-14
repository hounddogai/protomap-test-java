package com.acme.finance.revrec.performanceobligation.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a performance obligation allocation and its current status. */
public final class PerformanceObligationAllocation {
    private final String code;
    private final String name;
    private int windowDays;
    private final int tenorDays;
    private double cost;
    private final double ceiling;
    private final int batchSize;
    private final double ratio;
    private final String contactEmail;
    private final String label;
    private final int limit;
    private PerformanceObligationAllocationStatus status;

    public PerformanceObligationAllocation(
            String code,
            String name,
            int windowDays,
            int tenorDays,
            double cost,
            double ceiling,
            int batchSize,
            double ratio,
            String contactEmail,
            String label,
            int limit,
            PerformanceObligationAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.tenorDays = tenorDays;
        this.cost = cost;
        this.ceiling = ceiling;
        this.batchSize = batchSize;
        this.ratio = ratio;
        this.contactEmail = contactEmail;
        this.label = label;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getRatio() {
        return ratio;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getLabel() {
        return label;
    }

    public int getLimit() {
        return limit;
    }

    public PerformanceObligationAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationAllocationStatus status) {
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

    public boolean canMoveTo(PerformanceObligationAllocationStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == PerformanceObligationAllocationStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == PerformanceObligationAllocationStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double weightedVolume() {
        return Math.round((double) batchSize * (double) limit * 100.0) / 100.0;
    }

    public PerformanceObligationAllocation copy() {
        return new PerformanceObligationAllocation(
                code,
                name,
                windowDays,
                tenorDays,
                cost,
                ceiling,
                batchSize,
                ratio,
                contactEmail,
                label,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
