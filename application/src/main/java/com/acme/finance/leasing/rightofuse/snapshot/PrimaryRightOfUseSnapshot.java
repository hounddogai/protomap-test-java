package com.acme.finance.leasing.rightofuse.snapshot;

import com.acme.finance.kit.text.Text;

/** One primary right of use snapshot, with what the planners need to act on it. */
public final class PrimaryRightOfUseSnapshot {
    private final String code;
    private String name;
    private final double ceiling;
    private String notes;
    private final boolean approved;
    private final int limit;
    private int revision;
    private final boolean visible;
    private String fiscalPeriod;
    private PrimaryRightOfUseSnapshotStatus status;

    public PrimaryRightOfUseSnapshot(
            String code,
            String name,
            double ceiling,
            String notes,
            boolean approved,
            int limit,
            int revision,
            boolean visible,
            String fiscalPeriod,
            PrimaryRightOfUseSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.notes = notes;
        this.approved = approved;
        this.limit = limit;
        this.revision = revision;
        this.visible = visible;
        this.fiscalPeriod = fiscalPeriod;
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

    public double getCeiling() {
        return ceiling;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getLimit() {
        return limit;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public PrimaryRightOfUseSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryRightOfUseSnapshotStatus status) {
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

    public boolean canMoveTo(PrimaryRightOfUseSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == PrimaryRightOfUseSnapshotStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PrimaryRightOfUseSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary right of use snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedTotal() {
        return Math.round((ceiling - (double) limit) * 100.0) / 100.0;
    }

    public PrimaryRightOfUseSnapshot copy() {
        return new PrimaryRightOfUseSnapshot(
                code,
                name,
                ceiling,
                notes,
                approved,
                limit,
                revision,
                visible,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
