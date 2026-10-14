package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.text.Text;

/** A global lease manifest as the lease team keeps it. */
public final class GlobalLeaseManifest {
    private final String code;
    private final String title;
    private final double score;
    private final boolean visible;
    private final int valueDate;
    private final double minimum;
    private final boolean archived;
    private final double exposure;
    private final int capacity;
    private final double weight;
    private final double floorValue;
    private GlobalLeaseManifestStatus status;

    public GlobalLeaseManifest(
            String code,
            String title,
            double score,
            boolean visible,
            int valueDate,
            double minimum,
            boolean archived,
            double exposure,
            int capacity,
            double weight,
            double floorValue,
            GlobalLeaseManifestStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.visible = visible;
        this.valueDate = valueDate;
        this.minimum = minimum;
        this.archived = archived;
        this.exposure = exposure;
        this.capacity = capacity;
        this.weight = weight;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getScore() {
        return score;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getExposure() {
        return exposure;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getWeight() {
        return weight;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public GlobalLeaseManifestStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalLeaseManifestStatus status) {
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

    public boolean canMoveTo(GlobalLeaseManifestStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == GlobalLeaseManifestStatus.REJECTED || next == GlobalLeaseManifestStatus.WITHDRAWN;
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

    public void moveTo(GlobalLeaseManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global lease manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedValue() {
        return Math.round((minimum + (double) capacity) * 100.0) / 100.0;
    }

    public GlobalLeaseManifest copy() {
        return new GlobalLeaseManifest(
                code,
                title,
                score,
                visible,
                valueDate,
                minimum,
                archived,
                exposure,
                capacity,
                weight,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
