package com.acme.finance.closeops.reconciliation.group;

import com.acme.finance.kit.text.Text;

/** A rolling reconciliation segment as the reconciliation team keeps it. */
public final class RollingReconciliationSegment {
    private final String code;
    private final String name;
    private final double threshold;
    private int endsAt;
    private final boolean active;
    private RollingReconciliationSegmentStatus status;

    public RollingReconciliationSegment(
            String code,
            String name,
            double threshold,
            int endsAt,
            boolean active,
            RollingReconciliationSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.endsAt = endsAt;
        this.active = active;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public boolean isActive() {
        return active;
    }

    public RollingReconciliationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(RollingReconciliationSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingReconciliationSegmentStatus next) {
        switch (status) {
            case NEW -> {
                return next == RollingReconciliationSegmentStatus.QUEUED;
            }
            case QUEUED -> {
                return next == RollingReconciliationSegmentStatus.RUNNING;
            }
            case RUNNING -> {
                return next == RollingReconciliationSegmentStatus.DONE;
            }
            case DONE -> {
                return next == RollingReconciliationSegmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RollingReconciliationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling reconciliation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "rolling reconciliation segment", code);
    }

    public double effectiveExposure() {
        return Math.round((double) endsAt * threshold * 100.0) / 100.0;
    }

    public RollingReconciliationSegment copy() {
        return new RollingReconciliationSegment(code, name, threshold, endsAt, active, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
