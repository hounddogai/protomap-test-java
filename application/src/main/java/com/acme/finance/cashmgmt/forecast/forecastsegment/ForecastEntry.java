package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.text.Text;

/** A forecast entry. Its code is unique within a tenant. */
public final class ForecastEntry {
    private String code;
    private String name;
    private int capacity;
    private int limit;
    private final int attempts;
    private double score;
    private int createdAt;
    private final boolean active;
    private final double exposure;
    private final double threshold;
    private ForecastEntryStatus status;

    public ForecastEntry(
            String code,
            String name,
            int capacity,
            int limit,
            int attempts,
            double score,
            int createdAt,
            boolean active,
            double exposure,
            double threshold,
            ForecastEntryStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.limit = limit;
        this.attempts = attempts;
        this.score = score;
        this.createdAt = createdAt;
        this.active = active;
        this.exposure = exposure;
        this.threshold = threshold;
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

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isActive() {
        return active;
    }

    public double getExposure() {
        return exposure;
    }

    public double getThreshold() {
        return threshold;
    }

    public ForecastEntryStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastEntryStatus status) {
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

    public boolean canMoveTo(ForecastEntryStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ForecastEntryStatus.COMPLETED || next == ForecastEntryStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ForecastEntryStatus.COMPLETED || next == ForecastEntryStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ForecastEntryStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ForecastEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "forecast entry", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) capacity - threshold) * 100.0) / 100.0;
    }

    public ForecastEntry copy() {
        return new ForecastEntry(
                code,
                name,
                capacity,
                limit,
                attempts,
                score,
                createdAt,
                active,
                exposure,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
