package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.text.Text;

/** One allocation override, with what the planners need to act on it. */
public final class AllocationOverride {
    private String code;
    private final String name;
    private int durationMinutes;
    private final String channel;
    private int revision;
    private int createdAt;
    private AllocationOverrideStatus status;

    public AllocationOverride(
            String code,
            String name,
            int durationMinutes,
            String channel,
            int revision,
            int createdAt,
            AllocationOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.channel = channel;
        this.revision = revision;
        this.createdAt = createdAt;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public String getChannel() {
        return channel;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public AllocationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationOverrideStatus status) {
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

    public boolean canMoveTo(AllocationOverrideStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == AllocationOverrideStatus.ACTIVE;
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
                return next == AllocationOverrideStatus.SUSPENDED || next == AllocationOverrideStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == AllocationOverrideStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AllocationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "allocation override", code);
    }

    public double netVolume() {
        return Math.round((double) revision * (double) createdAt * 100.0) / 100.0;
    }

    public AllocationOverride copy() {
        return new AllocationOverride(code, name, durationMinutes, channel, revision, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
