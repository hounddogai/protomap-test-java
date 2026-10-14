package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.text.Text;

/** A reconciliation snapshot. Its code is unique within a tenant. */
public final class ReconciliationSnapshot {
    private final String code;
    private final String name;
    private int version;
    private final String externalRef;
    private final int capacity;
    private final int retries;
    private final String unit;
    private final String source;
    private final String country;
    private ReconciliationSnapshotStatus status;

    public ReconciliationSnapshot(
            String code,
            String name,
            int version,
            String externalRef,
            int capacity,
            int retries,
            String unit,
            String source,
            String country,
            ReconciliationSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.version = version;
        this.externalRef = externalRef;
        this.capacity = capacity;
        this.retries = retries;
        this.unit = unit;
        this.source = source;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getRetries() {
        return retries;
    }

    public String getUnit() {
        return unit;
    }

    public String getSource() {
        return source;
    }

    public String getCountry() {
        return country;
    }

    public ReconciliationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationSnapshotStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ReconciliationSnapshotStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ReconciliationSnapshotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round(((double) retries + (double) capacity) * 100.0) / 100.0;
    }

    public ReconciliationSnapshot copy() {
        return new ReconciliationSnapshot(
                code,
                name,
                version,
                externalRef,
                capacity,
                retries,
                unit,
                source,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
