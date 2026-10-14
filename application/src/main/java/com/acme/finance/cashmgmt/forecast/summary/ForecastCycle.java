package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.text.Text;

/** A forecast cycle. Its code is unique within a tenant. */
public final class ForecastCycle {
    private final String code;
    private final String name;
    private final boolean archived;
    private final int attempts;
    private int version;
    private final double ratio;
    private final int capacity;
    private final String source;
    private int createdAt;
    private final String timezone;
    private final boolean pinned;
    private ForecastCycleStatus status;

    public ForecastCycle(
            String code,
            String name,
            boolean archived,
            int attempts,
            int version,
            double ratio,
            int capacity,
            String source,
            int createdAt,
            String timezone,
            boolean pinned,
            ForecastCycleStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.attempts = attempts;
        this.version = version;
        this.ratio = ratio;
        this.capacity = capacity;
        this.source = source;
        this.createdAt = createdAt;
        this.timezone = timezone;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getRatio() {
        return ratio;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getSource() {
        return source;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isPinned() {
        return pinned;
    }

    public ForecastCycleStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ForecastCycleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ForecastCycleStatus.APPROVED || next == ForecastCycleStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ForecastCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveExposure() {
        return Math.round(ratio * (double) version * 100.0) / 100.0;
    }

    public ForecastCycle copy() {
        return new ForecastCycle(
                code,
                name,
                archived,
                attempts,
                version,
                ratio,
                capacity,
                source,
                createdAt,
                timezone,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
