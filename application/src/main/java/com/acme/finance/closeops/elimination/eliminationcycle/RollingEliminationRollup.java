package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.text.Text;

/** One rolling elimination rollup, with what the planners need to act on it. */
public final class RollingEliminationRollup {
    private final String code;
    private String name;
    private final int durationMinutes;
    private final int valueDate;
    private final String checksum;
    private String country;
    private final int retries;
    private final int capacity;
    private RollingEliminationRollupStatus status;

    public RollingEliminationRollup(
            String code,
            String name,
            int durationMinutes,
            int valueDate,
            String checksum,
            String country,
            int retries,
            int capacity,
            RollingEliminationRollupStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.valueDate = valueDate;
        this.checksum = checksum;
        this.country = country;
        this.retries = retries;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getRetries() {
        return retries;
    }

    public int getCapacity() {
        return capacity;
    }

    public RollingEliminationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(RollingEliminationRollupStatus status) {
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

    public boolean canMoveTo(RollingEliminationRollupStatus next) {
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
                return next == RollingEliminationRollupStatus.EXPIRED;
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

    public void moveTo(RollingEliminationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling elimination rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rolling elimination rollup", code);
    }

    public double projectedValue() {
        return Math.round(((double) retries - (double) capacity) * 100.0) / 100.0;
    }

    public RollingEliminationRollup copy() {
        return new RollingEliminationRollup(
                code,
                name,
                durationMinutes,
                valueDate,
                checksum,
                country,
                retries,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
