package com.acme.finance.investor.distribution.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a distribution metric and its current status. */
public final class DistributionMetric {
    private final String code;
    private final String name;
    private final double margin;
    private final String timezone;
    private final int valueDate;
    private final int batchSize;
    private DistributionMetricStatus status;

    public DistributionMetric(
            String code,
            String name,
            double margin,
            String timezone,
            int valueDate,
            int batchSize,
            DistributionMetricStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.timezone = timezone;
        this.valueDate = valueDate;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMargin() {
        return margin;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public DistributionMetricStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionMetricStatus status) {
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

    public boolean canMoveTo(DistributionMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == DistributionMetricStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DistributionMetricStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == DistributionMetricStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DistributionMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveLoad() {
        return Math.round(((double) batchSize - (double) valueDate) * 100.0) / 100.0;
    }

    public DistributionMetric copy() {
        return new DistributionMetric(code, name, margin, timezone, valueDate, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
