package com.acme.finance.cashmgmt.sweep.batch;

import com.acme.finance.kit.text.Text;

/** A weighted sweep forecast as the sweep team keeps it. */
public final class WeightedSweepForecast {
    private String code;
    private String label;
    private final int batchSize;
    private final boolean active;
    private int expiresAt;
    private final String counterparty;
    private final int tenorDays;
    private double weight;
    private WeightedSweepForecastStatus status;

    public WeightedSweepForecast(
            String code,
            String label,
            int batchSize,
            boolean active,
            int expiresAt,
            String counterparty,
            int tenorDays,
            double weight,
            WeightedSweepForecastStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.active = active;
        this.expiresAt = expiresAt;
        this.counterparty = counterparty;
        this.tenorDays = tenorDays;
        this.weight = weight;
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

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isActive() {
        return active;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public WeightedSweepForecastStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedSweepForecastStatus status) {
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

    public boolean canMoveTo(WeightedSweepForecastStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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
                return next == WeightedSweepForecastStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(WeightedSweepForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted sweep forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedValue() {
        return Math.round(((double) batchSize + (double) expiresAt) * 100.0) / 100.0;
    }

    public WeightedSweepForecast copy() {
        return new WeightedSweepForecast(
                code,
                label,
                batchSize,
                active,
                expiresAt,
                counterparty,
                tenorDays,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
