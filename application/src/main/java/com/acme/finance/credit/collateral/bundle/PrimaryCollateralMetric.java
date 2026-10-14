package com.acme.finance.credit.collateral.bundle;

import com.acme.finance.kit.text.Text;

/** One primary collateral metric, with what the planners need to act on it. */
public final class PrimaryCollateralMetric {
    private final String code;
    private final String label;
    private final int windowDays;
    private final double amount;
    private final double budget;
    private final int capacity;
    private final int batchSize;
    private final String unit;
    private final int limit;
    private final String source;
    private final double threshold;
    private PrimaryCollateralMetricStatus status;

    public PrimaryCollateralMetric(
            String code,
            String label,
            int windowDays,
            double amount,
            double budget,
            int capacity,
            int batchSize,
            String unit,
            int limit,
            String source,
            double threshold,
            PrimaryCollateralMetricStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.amount = amount;
        this.budget = budget;
        this.capacity = capacity;
        this.batchSize = batchSize;
        this.unit = unit;
        this.limit = limit;
        this.source = source;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getAmount() {
        return amount;
    }

    public double getBudget() {
        return budget;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getUnit() {
        return unit;
    }

    public int getLimit() {
        return limit;
    }

    public String getSource() {
        return source;
    }

    public double getThreshold() {
        return threshold;
    }

    public PrimaryCollateralMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryCollateralMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryCollateralMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PrimaryCollateralMetricStatus.GRANTED || next == PrimaryCollateralMetricStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryCollateralMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary collateral metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netLoad() {
        return Math.round((double) limit * (double) batchSize * 100.0) / 100.0;
    }

    public PrimaryCollateralMetric copy() {
        return new PrimaryCollateralMetric(
                code,
                label,
                windowDays,
                amount,
                budget,
                capacity,
                batchSize,
                unit,
                limit,
                source,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
