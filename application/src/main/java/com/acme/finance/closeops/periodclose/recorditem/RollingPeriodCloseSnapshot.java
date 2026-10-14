package com.acme.finance.closeops.periodclose.recorditem;

import com.acme.finance.kit.text.Text;

/** A rolling period close snapshot as the period close team keeps it. */
public final class RollingPeriodCloseSnapshot {
    private final String code;
    private String title;
    private int version;
    private final String segment;
    private final boolean pinned;
    private double exposure;
    private RollingPeriodCloseSnapshotStatus status;

    public RollingPeriodCloseSnapshot(
            String code,
            String title,
            int version,
            String segment,
            boolean pinned,
            double exposure,
            RollingPeriodCloseSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.segment = segment;
        this.pinned = pinned;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSegment() {
        return segment;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public RollingPeriodCloseSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(RollingPeriodCloseSnapshotStatus status) {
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

    public boolean canMoveTo(RollingPeriodCloseSnapshotStatus next) {
        switch (status) {
            case NEW -> {
                return next == RollingPeriodCloseSnapshotStatus.FAILED;
            }
            case QUEUED -> {
                return next == RollingPeriodCloseSnapshotStatus.RUNNING;
            }
            case RUNNING -> {
                return next == RollingPeriodCloseSnapshotStatus.DONE;
            }
            case DONE -> {
                return next == RollingPeriodCloseSnapshotStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(RollingPeriodCloseSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling period close snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveValue() {
        return Math.round((exposure - (double) version) * 100.0) / 100.0;
    }

    public RollingPeriodCloseSnapshot copy() {
        return new RollingPeriodCloseSnapshot(code, title, version, segment, pinned, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
