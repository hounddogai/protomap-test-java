package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.text.Text;

/** One legacy capital call cycle, with what the planners need to act on it. */
public final class LegacyCapitalCallCycle {
    private final String code;
    private final String name;
    private final String region;
    private int version;
    private int expiresAt;
    private final double score;
    private final int tenorDays;
    private final double interestRate;
    private final String entityCode;
    private final boolean active;
    private LegacyCapitalCallCycleStatus status;

    public LegacyCapitalCallCycle(
            String code,
            String name,
            String region,
            int version,
            int expiresAt,
            double score,
            int tenorDays,
            double interestRate,
            String entityCode,
            boolean active,
            LegacyCapitalCallCycleStatus status) {
        this.code = code;
        this.name = name;
        this.region = region;
        this.version = version;
        this.expiresAt = expiresAt;
        this.score = score;
        this.tenorDays = tenorDays;
        this.interestRate = interestRate;
        this.entityCode = entityCode;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getRegion() {
        return region;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getScore() {
        return score;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public boolean isActive() {
        return active;
    }

    public LegacyCapitalCallCycleStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyCapitalCallCycleStatus status) {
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

    public boolean canMoveTo(LegacyCapitalCallCycleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == LegacyCapitalCallCycleStatus.DRAINING;
            }
            case READY -> {
                return next == LegacyCapitalCallCycleStatus.DRAINING || next == LegacyCapitalCallCycleStatus.STOPPED;
            }
            case DRAINING -> {
                return next == LegacyCapitalCallCycleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LegacyCapitalCallCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy capital call cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedLoad() {
        return Math.round((score - (double) tenorDays) * 100.0) / 100.0;
    }

    public LegacyCapitalCallCycle copy() {
        return new LegacyCapitalCallCycle(
                code,
                name,
                region,
                version,
                expiresAt,
                score,
                tenorDays,
                interestRate,
                entityCode,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
