package com.acme.finance.investor.allocation.snapshot;

import com.acme.finance.kit.text.Text;

/** One legacy allocation snapshot, with what the planners need to act on it. */
public final class LegacyAllocationSnapshot {
    private String code;
    private String title;
    private final String summary;
    private final String channel;
    private final int windowDays;
    private int createdAt;
    private final int limit;
    private int revision;
    private final int priority;
    private final double exposure;
    private LegacyAllocationSnapshotStatus status;

    public LegacyAllocationSnapshot(
            String code,
            String title,
            String summary,
            String channel,
            int windowDays,
            int createdAt,
            int limit,
            int revision,
            int priority,
            double exposure,
            LegacyAllocationSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.channel = channel;
        this.windowDays = windowDays;
        this.createdAt = createdAt;
        this.limit = limit;
        this.revision = revision;
        this.priority = priority;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSummary() {
        return summary;
    }

    public String getChannel() {
        return channel;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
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

    public int getPriority() {
        return priority;
    }

    public double getExposure() {
        return exposure;
    }

    public LegacyAllocationSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAllocationSnapshotStatus status) {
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

    public boolean canMoveTo(LegacyAllocationSnapshotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == LegacyAllocationSnapshotStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LegacyAllocationSnapshotStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyAllocationSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy allocation snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedExposure() {
        return Math.round((exposure + (double) revision) * 100.0) / 100.0;
    }

    public LegacyAllocationSnapshot copy() {
        return new LegacyAllocationSnapshot(
                code,
                title,
                summary,
                channel,
                windowDays,
                createdAt,
                limit,
                revision,
                priority,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
