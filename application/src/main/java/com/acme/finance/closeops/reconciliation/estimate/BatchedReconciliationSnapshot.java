package com.acme.finance.closeops.reconciliation.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a batched reconciliation snapshot and its current status. */
public final class BatchedReconciliationSnapshot {
    private String code;
    private final String name;
    private String notes;
    private final boolean visible;
    private final boolean pinned;
    private final boolean archived;
    private double threshold;
    private final double minimum;
    private BatchedReconciliationSnapshotStatus status;

    public BatchedReconciliationSnapshot(
            String code,
            String name,
            String notes,
            boolean visible,
            boolean pinned,
            boolean archived,
            double threshold,
            double minimum,
            BatchedReconciliationSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.notes = notes;
        this.visible = visible;
        this.pinned = pinned;
        this.archived = archived;
        this.threshold = threshold;
        this.minimum = minimum;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isPinned() {
        return pinned;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public double getMinimum() {
        return minimum;
    }

    public BatchedReconciliationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedReconciliationSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedReconciliationSnapshotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedReconciliationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched reconciliation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "batched reconciliation snapshot", code);
    }

    public double adjustedVolume() {
        return Math.round((threshold + minimum) * 100.0) / 100.0;
    }

    public BatchedReconciliationSnapshot copy() {
        return new BatchedReconciliationSnapshot(
                code,
                name,
                notes,
                visible,
                pinned,
                archived,
                threshold,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
