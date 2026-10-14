package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.text.Text;

/** One sweep snapshot, with what the planners need to act on it. */
public final class SweepSnapshot {
    private final String code;
    private final String name;
    private final double principal;
    private final String checksum;
    private int version;
    private final String reviewer;
    private final double fxRate;
    private SweepSnapshotStatus status;

    public SweepSnapshot(
            String code,
            String name,
            double principal,
            String checksum,
            int version,
            String reviewer,
            double fxRate,
            SweepSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.checksum = checksum;
        this.version = version;
        this.reviewer = reviewer;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getFxRate() {
        return fxRate;
    }

    public SweepSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(SweepSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepSnapshotStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == SweepSnapshotStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == SweepSnapshotStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == SweepSnapshotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SweepSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "sweep snapshot", code);
    }

    public double effectiveValue() {
        return Math.round((fxRate - (double) version) * 100.0) / 100.0;
    }

    public SweepSnapshot copy() {
        return new SweepSnapshot(code, name, principal, checksum, version, reviewer, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
