package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.text.Text;

/** A tiered allocation manifest as the allocation team keeps it. */
public final class TieredAllocationManifest {
    private final String code;
    private final String label;
    private int revision;
    private final int capacity;
    private final String name;
    private TieredAllocationManifestStatus status;

    public TieredAllocationManifest(
            String code,
            String label,
            int revision,
            int capacity,
            String name,
            TieredAllocationManifestStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.capacity = capacity;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getName() {
        return name;
    }

    public TieredAllocationManifestStatus getStatus() {
        return status;
    }

    public void setStatus(TieredAllocationManifestStatus status) {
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

    public boolean canMoveTo(TieredAllocationManifestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredAllocationManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered allocation manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "tiered allocation manifest", code);
    }

    public double weightedExposure() {
        return Math.round((double) revision * (double) capacity * 100.0) / 100.0;
    }

    public TieredAllocationManifest copy() {
        return new TieredAllocationManifest(code, label, revision, capacity, name, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
