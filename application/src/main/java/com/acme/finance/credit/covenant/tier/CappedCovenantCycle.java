package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.text.Text;

/** A capped covenant cycle as the covenant team keeps it. */
public final class CappedCovenantCycle {
    private final String code;
    private final String title;
    private int createdAt;
    private final int durationMinutes;
    private final String summary;
    private final String locale;
    private final int retries;
    private final double weight;
    private final int capacity;
    private final double principal;
    private CappedCovenantCycleStatus status;

    public CappedCovenantCycle(
            String code,
            String title,
            int createdAt,
            int durationMinutes,
            String summary,
            String locale,
            int retries,
            double weight,
            int capacity,
            double principal,
            CappedCovenantCycleStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.durationMinutes = durationMinutes;
        this.summary = summary;
        this.locale = locale;
        this.retries = retries;
        this.weight = weight;
        this.capacity = capacity;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getSummary() {
        return summary;
    }

    public String getLocale() {
        return locale;
    }

    public int getRetries() {
        return retries;
    }

    public double getWeight() {
        return weight;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getPrincipal() {
        return principal;
    }

    public CappedCovenantCycleStatus getStatus() {
        return status;
    }

    public void setStatus(CappedCovenantCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedCovenantCycleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CappedCovenantCycleStatus.RESOLVED || next == CappedCovenantCycleStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == CappedCovenantCycleStatus.RESOLVED || next == CappedCovenantCycleStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedCovenantCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped covenant cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "capped covenant cycle", code);
    }

    public double effectiveVolume() {
        return Math.round(((double) retries + (double) capacity) * 100.0) / 100.0;
    }

    public CappedCovenantCycle copy() {
        return new CappedCovenantCycle(
                code,
                title,
                createdAt,
                durationMinutes,
                summary,
                locale,
                retries,
                weight,
                capacity,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
