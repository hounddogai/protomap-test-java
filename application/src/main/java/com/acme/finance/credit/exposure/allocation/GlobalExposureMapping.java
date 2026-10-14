package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.text.Text;

/** One global exposure mapping, with what the planners need to act on it. */
public final class GlobalExposureMapping {
    private String code;
    private String name;
    private final boolean archived;
    private final double cost;
    private final double rate;
    private final String ownerId;
    private final String timezone;
    private int capacity;
    private GlobalExposureMappingStatus status;

    public GlobalExposureMapping(
            String code,
            String name,
            boolean archived,
            double cost,
            double rate,
            String ownerId,
            String timezone,
            int capacity,
            GlobalExposureMappingStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.cost = cost;
        this.rate = rate;
        this.ownerId = ownerId;
        this.timezone = timezone;
        this.capacity = capacity;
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

    public void setName(String name) {
        this.name = name;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getCost() {
        return cost;
    }

    public double getRate() {
        return rate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public GlobalExposureMappingStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalExposureMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalExposureMappingStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == GlobalExposureMappingStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalExposureMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global exposure mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global exposure mapping", code);
    }

    public double adjustedVolume() {
        return Math.round((rate - cost) * 100.0) / 100.0;
    }

    public GlobalExposureMapping copy() {
        return new GlobalExposureMapping(code, name, archived, cost, rate, ownerId, timezone, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
