package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.text.Text;

/** A collateral checkpoint. Its code is unique within a tenant. */
public final class CollateralCheckpoint {
    private String code;
    private String name;
    private final int batchSize;
    private final double ratio;
    private int limit;
    private final int valueDate;
    private final double exposure;
    private int revision;
    private CollateralCheckpointStatus status;

    public CollateralCheckpoint(
            String code,
            String name,
            int batchSize,
            double ratio,
            int limit,
            int valueDate,
            double exposure,
            int revision,
            CollateralCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.ratio = ratio;
        this.limit = limit;
        this.valueDate = valueDate;
        this.exposure = exposure;
        this.revision = revision;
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

    public int getBatchSize() {
        return batchSize;
    }

    public double getRatio() {
        return ratio;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getExposure() {
        return exposure;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public CollateralCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralCheckpointStatus status) {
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

    public boolean canMoveTo(CollateralCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CollateralCheckpointStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == CollateralCheckpointStatus.PUBLISHED;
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

    public void moveTo(CollateralCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "collateral checkpoint", code);
    }

    public double effectiveLoad() {
        return Math.round((double) batchSize * ratio * 100.0) / 100.0;
    }

    public CollateralCheckpoint copy() {
        return new CollateralCheckpoint(code, name, batchSize, ratio, limit, valueDate, exposure, revision, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
