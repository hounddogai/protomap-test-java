package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.text.Text;

/** A pending remeasurement snapshot as the remeasurement team keeps it. */
public final class PendingRemeasurementSnapshot {
    private final String code;
    private final String label;
    private final double rate;
    private final String reviewer;
    private final String summary;
    private final double exposure;
    private final String notes;
    private final double interestRate;
    private PendingRemeasurementSnapshotStatus status;

    public PendingRemeasurementSnapshot(
            String code,
            String label,
            double rate,
            String reviewer,
            String summary,
            double exposure,
            String notes,
            double interestRate,
            PendingRemeasurementSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.reviewer = reviewer;
        this.summary = summary;
        this.exposure = exposure;
        this.notes = notes;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getSummary() {
        return summary;
    }

    public double getExposure() {
        return exposure;
    }

    public String getNotes() {
        return notes;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public PendingRemeasurementSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(PendingRemeasurementSnapshotStatus status) {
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

    public boolean canMoveTo(PendingRemeasurementSnapshotStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PendingRemeasurementSnapshotStatus.PENDING || next == PendingRemeasurementSnapshotStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PendingRemeasurementSnapshotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PendingRemeasurementSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending remeasurement snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedLoad() {
        return Math.round((exposure + interestRate) * 100.0) / 100.0;
    }

    public PendingRemeasurementSnapshot copy() {
        return new PendingRemeasurementSnapshot(
                code,
                label,
                rate,
                reviewer,
                summary,
                exposure,
                notes,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
