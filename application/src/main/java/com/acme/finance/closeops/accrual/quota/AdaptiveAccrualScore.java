package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.text.Text;

/** A adaptive accrual score as the accrual team keeps it. */
public final class AdaptiveAccrualScore {
    private final String code;
    private final String name;
    private final int capacity;
    private final int windowDays;
    private final String category;
    private final int limit;
    private final String fiscalPeriod;
    private int startsAt;
    private AdaptiveAccrualScoreStatus status;

    public AdaptiveAccrualScore(
            String code,
            String name,
            int capacity,
            int windowDays,
            String category,
            int limit,
            String fiscalPeriod,
            int startsAt,
            AdaptiveAccrualScoreStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.windowDays = windowDays;
        this.category = category;
        this.limit = limit;
        this.fiscalPeriod = fiscalPeriod;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCategory() {
        return category;
    }

    public int getLimit() {
        return limit;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public AdaptiveAccrualScoreStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveAccrualScoreStatus status) {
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

    public boolean canMoveTo(AdaptiveAccrualScoreStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == AdaptiveAccrualScoreStatus.READY || next == AdaptiveAccrualScoreStatus.STOPPED;
            }
            case READY -> {
                return next == AdaptiveAccrualScoreStatus.DRAINING || next == AdaptiveAccrualScoreStatus.STOPPED;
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

    public void moveTo(AdaptiveAccrualScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive accrual score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "adaptive accrual score", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) capacity + (double) windowDays) * 100.0) / 100.0;
    }

    public AdaptiveAccrualScore copy() {
        return new AdaptiveAccrualScore(
                code,
                name,
                capacity,
                windowDays,
                category,
                limit,
                fiscalPeriod,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
