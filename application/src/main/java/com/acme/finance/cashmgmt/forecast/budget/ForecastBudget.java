package com.acme.finance.cashmgmt.forecast.budget;

import com.acme.finance.kit.text.Text;

/** One forecast budget, with what the planners need to act on it. */
public final class ForecastBudget {
    private final String code;
    private final String label;
    private final int batchSize;
    private final String entityCode;
    private final String ownerId;
    private final int capacity;
    private final double score;
    private final String timezone;
    private final String country;
    private final double threshold;
    private ForecastBudgetStatus status;

    public ForecastBudget(
            String code,
            String label,
            int batchSize,
            String entityCode,
            String ownerId,
            int capacity,
            double score,
            String timezone,
            String country,
            double threshold,
            ForecastBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.entityCode = entityCode;
        this.ownerId = ownerId;
        this.capacity = capacity;
        this.score = score;
        this.timezone = timezone;
        this.country = country;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getScore() {
        return score;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getCountry() {
        return country;
    }

    public double getThreshold() {
        return threshold;
    }

    public ForecastBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastBudgetStatus status) {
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

    public boolean canMoveTo(ForecastBudgetStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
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
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ForecastBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedVolume() {
        return Math.round(threshold * score * 100.0) / 100.0;
    }

    public ForecastBudget copy() {
        return new ForecastBudget(
                code,
                label,
                batchSize,
                entityCode,
                ownerId,
                capacity,
                score,
                timezone,
                country,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
