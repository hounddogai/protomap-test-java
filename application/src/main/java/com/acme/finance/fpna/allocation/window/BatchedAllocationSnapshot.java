package com.acme.finance.fpna.allocation.window;

import com.acme.finance.kit.text.Text;

/** The record of a batched allocation snapshot and its current status. */
public final class BatchedAllocationSnapshot {
    private final String code;
    private String title;
    private final double taxRate;
    private final int capacity;
    private final boolean pinned;
    private int version;
    private final String timezone;
    private BatchedAllocationSnapshotStatus status;

    public BatchedAllocationSnapshot(
            String code,
            String title,
            double taxRate,
            int capacity,
            boolean pinned,
            int version,
            String timezone,
            BatchedAllocationSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.capacity = capacity;
        this.pinned = pinned;
        this.version = version;
        this.timezone = timezone;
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

    public double getTaxRate() {
        return taxRate;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getTimezone() {
        return timezone;
    }

    public BatchedAllocationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedAllocationSnapshotStatus status) {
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

    public boolean canMoveTo(BatchedAllocationSnapshotStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == BatchedAllocationSnapshotStatus.ACTIVE;
            }
            case PENDING -> {
                return next == BatchedAllocationSnapshotStatus.ACTIVE || next == BatchedAllocationSnapshotStatus.CLOSED;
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
                return next == BatchedAllocationSnapshotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BatchedAllocationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched allocation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netVolume() {
        return Math.round((double) capacity * taxRate * 100.0) / 100.0;
    }

    public BatchedAllocationSnapshot copy() {
        return new BatchedAllocationSnapshot(code, title, taxRate, capacity, pinned, version, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
