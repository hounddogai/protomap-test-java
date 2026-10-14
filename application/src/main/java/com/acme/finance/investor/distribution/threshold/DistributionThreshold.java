package com.acme.finance.investor.distribution.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a distribution threshold and its current status. */
public final class DistributionThreshold {
    private final String code;
    private final String title;
    private double floorValue;
    private int updatedAt;
    private String entityCode;
    private final double weight;
    private String currency;
    private final double budget;
    private final String name;
    private DistributionThresholdStatus status;

    public DistributionThreshold(
            String code,
            String title,
            double floorValue,
            int updatedAt,
            String entityCode,
            double weight,
            String currency,
            double budget,
            String name,
            DistributionThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.updatedAt = updatedAt;
        this.entityCode = entityCode;
        this.weight = weight;
        this.currency = currency;
        this.budget = budget;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getWeight() {
        return weight;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getBudget() {
        return budget;
    }

    public String getName() {
        return name;
    }

    public DistributionThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionThresholdStatus status) {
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

    public boolean canMoveTo(DistributionThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DistributionThresholdStatus.COMPLETED || next == DistributionThresholdStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == DistributionThresholdStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DistributionThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedTotal() {
        return Math.round((budget + weight) * 100.0) / 100.0;
    }

    public DistributionThreshold copy() {
        return new DistributionThreshold(
                code,
                title,
                floorValue,
                updatedAt,
                entityCode,
                weight,
                currency,
                budget,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
