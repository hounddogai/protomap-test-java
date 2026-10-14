package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a fallback headcount plan snapshot and its current status. */
public final class FallbackHeadcountPlanSnapshot {
    private final String code;
    private String name;
    private int retries;
    private final double ratio;
    private final String entityCode;
    private int updatedAt;
    private FallbackHeadcountPlanSnapshotStatus status;

    public FallbackHeadcountPlanSnapshot(
            String code,
            String name,
            int retries,
            double ratio,
            String entityCode,
            int updatedAt,
            FallbackHeadcountPlanSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.ratio = ratio;
        this.entityCode = entityCode;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getRatio() {
        return ratio;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public FallbackHeadcountPlanSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackHeadcountPlanSnapshotStatus status) {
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

    public boolean canMoveTo(FallbackHeadcountPlanSnapshotStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FallbackHeadcountPlanSnapshotStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == FallbackHeadcountPlanSnapshotStatus.COMPLETED || next == FallbackHeadcountPlanSnapshotStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == FallbackHeadcountPlanSnapshotStatus.COMPLETED || next == FallbackHeadcountPlanSnapshotStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == FallbackHeadcountPlanSnapshotStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FallbackHeadcountPlanSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback headcount plan snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedVolume() {
        return Math.round(ratio * (double) updatedAt * 100.0) / 100.0;
    }

    public FallbackHeadcountPlanSnapshot copy() {
        return new FallbackHeadcountPlanSnapshot(code, name, retries, ratio, entityCode, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
