package com.acme.finance.credit.rating.audit;

import com.acme.finance.kit.text.Text;

/** A rating checkpoint. Its code is unique within a tenant. */
public final class RatingCheckpoint {
    private final String code;
    private final String name;
    private final boolean pinned;
    private final int batchSize;
    private final double weight;
    private final double floorValue;
    private RatingCheckpointStatus status;

    public RatingCheckpoint(
            String code,
            String name,
            boolean pinned,
            int batchSize,
            double weight,
            double floorValue,
            RatingCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.batchSize = batchSize;
        this.weight = weight;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getWeight() {
        return weight;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public RatingCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(RatingCheckpointStatus status) {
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

    public boolean canMoveTo(RatingCheckpointStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RatingCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netTotal() {
        return Math.round((floorValue + weight) * 100.0) / 100.0;
    }

    public RatingCheckpoint copy() {
        return new RatingCheckpoint(code, name, pinned, batchSize, weight, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
