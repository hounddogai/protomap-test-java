package com.acme.finance.leasing.remeasurement.template;

import com.acme.finance.kit.text.Text;

/** The record of a weighted remeasurement ledger and its current status. */
public final class WeightedRemeasurementLedger {
    private final String code;
    private final String name;
    private final double maximum;
    private final boolean active;
    private int createdAt;
    private int revision;
    private WeightedRemeasurementLedgerStatus status;

    public WeightedRemeasurementLedger(
            String code,
            String name,
            double maximum,
            boolean active,
            int createdAt,
            int revision,
            WeightedRemeasurementLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.maximum = maximum;
        this.active = active;
        this.createdAt = createdAt;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isActive() {
        return active;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public WeightedRemeasurementLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedRemeasurementLedgerStatus status) {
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

    public boolean canMoveTo(WeightedRemeasurementLedgerStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == WeightedRemeasurementLedgerStatus.ACTIVE || next == WeightedRemeasurementLedgerStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedRemeasurementLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted remeasurement ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedExposure() {
        return Math.round(((double) createdAt + (double) revision) * 100.0) / 100.0;
    }

    public WeightedRemeasurementLedger copy() {
        return new WeightedRemeasurementLedger(code, name, maximum, active, createdAt, revision, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
