package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.kit.text.Text;

/** A filing threshold. Its code is unique within a tenant. */
public final class FilingThreshold {
    private String code;
    private String name;
    private String region;
    private double cost;
    private final String currency;
    private final String title;
    private final String entityCode;
    private final int durationMinutes;
    private final double weight;
    private final String reviewer;
    private FilingThresholdStatus status;

    public FilingThreshold(
            String code,
            String name,
            String region,
            double cost,
            String currency,
            String title,
            String entityCode,
            int durationMinutes,
            double weight,
            String reviewer,
            FilingThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.cost = cost;
        this.currency = currency;
        this.title = title;
        this.entityCode = entityCode;
        this.durationMinutes = durationMinutes;
        this.weight = weight;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public String getCurrency() {
        return currency;
    }

    public String getTitle() {
        return title;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getWeight() {
        return weight;
    }

    public String getReviewer() {
        return reviewer;
    }

    public FilingThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(FilingThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingThresholdStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FilingThresholdStatus.REJECTED || next == FilingThresholdStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == FilingThresholdStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FilingThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedTotal() {
        return Math.round((weight + (double) durationMinutes) * 100.0) / 100.0;
    }

    public FilingThreshold copy() {
        return new FilingThreshold(
                code,
                name,
                region,
                cost,
                currency,
                title,
                entityCode,
                durationMinutes,
                weight,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
