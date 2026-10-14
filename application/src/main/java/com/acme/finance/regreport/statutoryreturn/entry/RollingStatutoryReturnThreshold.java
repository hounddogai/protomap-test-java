package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.text.Text;

/** One rolling statutory return threshold, with what the planners need to act on it. */
public final class RollingStatutoryReturnThreshold {
    private final String code;
    private String name;
    private int updatedAt;
    private final int attempts;
    private String costCenter;
    private final double minimum;
    private int version;
    private final int createdAt;
    private final int retries;
    private String region;
    private final int graceDays;
    private RollingStatutoryReturnThresholdStatus status;

    public RollingStatutoryReturnThreshold(
            String code,
            String name,
            int updatedAt,
            int attempts,
            String costCenter,
            double minimum,
            int version,
            int createdAt,
            int retries,
            String region,
            int graceDays,
            RollingStatutoryReturnThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.attempts = attempts;
        this.costCenter = costCenter;
        this.minimum = minimum;
        this.version = version;
        this.createdAt = createdAt;
        this.retries = retries;
        this.region = region;
        this.graceDays = graceDays;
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

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public int getRetries() {
        return retries;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public RollingStatutoryReturnThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(RollingStatutoryReturnThresholdStatus status) {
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

    public boolean canMoveTo(RollingStatutoryReturnThresholdStatus next) {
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
                return next == RollingStatutoryReturnThresholdStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == RollingStatutoryReturnThresholdStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RollingStatutoryReturnThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling statutory return threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedValue() {
        return Math.round((minimum - (double) attempts) * 100.0) / 100.0;
    }

    public RollingStatutoryReturnThreshold copy() {
        return new RollingStatutoryReturnThreshold(
                code,
                name,
                updatedAt,
                attempts,
                costCenter,
                minimum,
                version,
                createdAt,
                retries,
                region,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
