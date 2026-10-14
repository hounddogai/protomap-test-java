package com.acme.finance.cashmgmt.pool.allocation;

import com.acme.finance.kit.text.Text;

/** One pool entry, with what the planners need to act on it. */
public final class PoolEntry {
    private final String code;
    private final String label;
    private final double exposure;
    private final String title;
    private final String notes;
    private final boolean pinned;
    private final int retries;
    private PoolEntryStatus status;

    public PoolEntry(
            String code,
            String label,
            double exposure,
            String title,
            String notes,
            boolean pinned,
            int retries,
            PoolEntryStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.title = title;
        this.notes = notes;
        this.pinned = pinned;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getExposure() {
        return exposure;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getRetries() {
        return retries;
    }

    public PoolEntryStatus getStatus() {
        return status;
    }

    public void setStatus(PoolEntryStatus status) {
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

    public boolean canMoveTo(PoolEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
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

    public void moveTo(PoolEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "pool entry", code);
    }

    public double netValue() {
        return Math.round(((double) retries + exposure) * 100.0) / 100.0;
    }

    public PoolEntry copy() {
        return new PoolEntry(code, label, exposure, title, notes, pinned, retries, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
