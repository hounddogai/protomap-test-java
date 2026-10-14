package com.acme.finance.leasing.lease.entry;

import com.acme.finance.kit.text.Text;

/** A weighted lease checkpoint. Its code is unique within a tenant. */
public final class WeightedLeaseCheckpoint {
    private final String code;
    private final String title;
    private final String name;
    private final String region;
    private final String entityCode;
    private final double maximum;
    private final double cost;
    private final double minimum;
    private WeightedLeaseCheckpointStatus status;

    public WeightedLeaseCheckpoint(
            String code,
            String title,
            String name,
            String region,
            String entityCode,
            double maximum,
            double cost,
            double minimum,
            WeightedLeaseCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.name = name;
        this.region = region;
        this.entityCode = entityCode;
        this.maximum = maximum;
        this.cost = cost;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getCost() {
        return cost;
    }

    public double getMinimum() {
        return minimum;
    }

    public WeightedLeaseCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedLeaseCheckpointStatus status) {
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

    public boolean canMoveTo(WeightedLeaseCheckpointStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == WeightedLeaseCheckpointStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == WeightedLeaseCheckpointStatus.COMPLETED || next == WeightedLeaseCheckpointStatus.CANCELLED;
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

    public void moveTo(WeightedLeaseCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted lease checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "weighted lease checkpoint", code);
    }

    public double projectedTotal() {
        return Math.round((minimum - maximum) * 100.0) / 100.0;
    }

    public WeightedLeaseCheckpoint copy() {
        return new WeightedLeaseCheckpoint(code, title, name, region, entityCode, maximum, cost, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
