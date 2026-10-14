package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.text.Text;

/** One default variance target, with what the planners need to act on it. */
public final class DefaultVarianceTarget {
    private final String code;
    private final String name;
    private final double threshold;
    private final double cost;
    private int startsAt;
    private final int retries;
    private final int batchSize;
    private final int createdAt;
    private final String region;
    private final boolean archived;
    private final String description;
    private DefaultVarianceTargetStatus status;

    public DefaultVarianceTarget(
            String code,
            String name,
            double threshold,
            double cost,
            int startsAt,
            int retries,
            int batchSize,
            int createdAt,
            String region,
            boolean archived,
            String description,
            DefaultVarianceTargetStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.cost = cost;
        this.startsAt = startsAt;
        this.retries = retries;
        this.batchSize = batchSize;
        this.createdAt = createdAt;
        this.region = region;
        this.archived = archived;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getCost() {
        return cost;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getRetries() {
        return retries;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public String getRegion() {
        return region;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getDescription() {
        return description;
    }

    public DefaultVarianceTargetStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultVarianceTargetStatus status) {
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

    public boolean canMoveTo(DefaultVarianceTargetStatus next) {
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
                return next == DefaultVarianceTargetStatus.IN_PROGRESS || next == DefaultVarianceTargetStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == DefaultVarianceTargetStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultVarianceTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default variance target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "default variance target", code);
    }

    public double weightedValue() {
        return Math.round(((double) batchSize - (double) retries) * 100.0) / 100.0;
    }

    public DefaultVarianceTarget copy() {
        return new DefaultVarianceTarget(
                code,
                name,
                threshold,
                cost,
                startsAt,
                retries,
                batchSize,
                createdAt,
                region,
                archived,
                description,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
