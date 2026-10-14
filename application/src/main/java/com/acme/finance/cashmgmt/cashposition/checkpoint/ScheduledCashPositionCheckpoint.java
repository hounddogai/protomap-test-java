package com.acme.finance.cashmgmt.cashposition.checkpoint;

import com.acme.finance.kit.text.Text;

/** A scheduled cash position checkpoint. Its code is unique within a tenant. */
public final class ScheduledCashPositionCheckpoint {
    private final String code;
    private final String label;
    private int createdAt;
    private final String source;
    private int version;
    private final String channel;
    private final double floorValue;
    private final double budget;
    private final int valueDate;
    private final double threshold;
    private ScheduledCashPositionCheckpointStatus status;

    public ScheduledCashPositionCheckpoint(
            String code,
            String label,
            int createdAt,
            String source,
            int version,
            String channel,
            double floorValue,
            double budget,
            int valueDate,
            double threshold,
            ScheduledCashPositionCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.source = source;
        this.version = version;
        this.channel = channel;
        this.floorValue = floorValue;
        this.budget = budget;
        this.valueDate = valueDate;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSource() {
        return source;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getChannel() {
        return channel;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getBudget() {
        return budget;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getThreshold() {
        return threshold;
    }

    public ScheduledCashPositionCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledCashPositionCheckpointStatus status) {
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

    public boolean canMoveTo(ScheduledCashPositionCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ScheduledCashPositionCheckpointStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ScheduledCashPositionCheckpointStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledCashPositionCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled cash position checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedLoad() {
        return Math.round(((double) valueDate - threshold) * 100.0) / 100.0;
    }

    public ScheduledCashPositionCheckpoint copy() {
        return new ScheduledCashPositionCheckpoint(
                code,
                label,
                createdAt,
                source,
                version,
                channel,
                floorValue,
                budget,
                valueDate,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
