package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.text.Text;

/** One global sweep snapshot, with what the planners need to act on it. */
public final class GlobalSweepSnapshot {
    private final String code;
    private final String title;
    private String category;
    private int createdAt;
    private int revision;
    private String segment;
    private final String currency;
    private int capacity;
    private GlobalSweepSnapshotStatus status;

    public GlobalSweepSnapshot(
            String code,
            String title,
            String category,
            int createdAt,
            int revision,
            String segment,
            String currency,
            int capacity,
            GlobalSweepSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.createdAt = createdAt;
        this.revision = revision;
        this.segment = segment;
        this.currency = currency;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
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

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getCurrency() {
        return currency;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public GlobalSweepSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalSweepSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalSweepSnapshotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalSweepSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global sweep snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedLoad() {
        return Math.round(((double) revision + (double) createdAt) * 100.0) / 100.0;
    }

    public GlobalSweepSnapshot copy() {
        return new GlobalSweepSnapshot(code, title, category, createdAt, revision, segment, currency, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
