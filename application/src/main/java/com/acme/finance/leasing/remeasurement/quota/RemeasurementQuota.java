package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.text.Text;

/** The record of a remeasurement quota and its current status. */
public final class RemeasurementQuota {
    private final String code;
    private final String name;
    private final String label;
    private int capacity;
    private String category;
    private double exposure;
    private final int batchSize;
    private RemeasurementQuotaStatus status;

    public RemeasurementQuota(
            String code,
            String name,
            String label,
            int capacity,
            String category,
            double exposure,
            int batchSize,
            RemeasurementQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.capacity = capacity;
        this.category = category;
        this.exposure = exposure;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLabel() {
        return label;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public RemeasurementQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementQuotaStatus status) {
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

    public boolean canMoveTo(RemeasurementQuotaStatus next) {
        switch (status) {
            case IDLE -> {
                return next == RemeasurementQuotaStatus.READY || next == RemeasurementQuotaStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == RemeasurementQuotaStatus.DRAINING || next == RemeasurementQuotaStatus.STOPPED;
            }
            case DRAINING -> {
                return next == RemeasurementQuotaStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double weightedTotal() {
        return Math.round((double) batchSize * (double) capacity * 100.0) / 100.0;
    }

    public RemeasurementQuota copy() {
        return new RemeasurementQuota(code, name, label, capacity, category, exposure, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
