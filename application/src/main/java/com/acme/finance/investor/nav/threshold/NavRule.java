package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.text.Text;

/** One nav rule, with what the planners need to act on it. */
public final class NavRule {
    private final String code;
    private final String title;
    private final double exposure;
    private final int capacity;
    private int expiresAt;
    private final double fxRate;
    private final int batchSize;
    private NavRuleStatus status;

    public NavRule(
            String code,
            String title,
            double exposure,
            int capacity,
            int expiresAt,
            double fxRate,
            int batchSize,
            NavRuleStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.capacity = capacity;
        this.expiresAt = expiresAt;
        this.fxRate = fxRate;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getExposure() {
        return exposure;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public NavRuleStatus getStatus() {
        return status;
    }

    public void setStatus(NavRuleStatus status) {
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

    public boolean canMoveTo(NavRuleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == NavRuleStatus.IN_REVIEW || next == NavRuleStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == NavRuleStatus.RESOLVED || next == NavRuleStatus.ARCHIVED;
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
                return next == NavRuleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(NavRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveExposure() {
        return Math.round(((double) capacity + exposure) * 100.0) / 100.0;
    }

    public NavRule copy() {
        return new NavRule(code, title, exposure, capacity, expiresAt, fxRate, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
