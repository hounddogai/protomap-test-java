package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.text.Text;

/** A statutory return threshold as the statutory return team keeps it. */
public final class StatutoryReturnThreshold {
    private final String code;
    private final String title;
    private final int windowDays;
    private final int durationMinutes;
    private final double fxRate;
    private int graceDays;
    private final double cost;
    private String entityCode;
    private String category;
    private StatutoryReturnThresholdStatus status;

    public StatutoryReturnThreshold(
            String code,
            String title,
            int windowDays,
            int durationMinutes,
            double fxRate,
            int graceDays,
            double cost,
            String entityCode,
            String category,
            StatutoryReturnThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.windowDays = windowDays;
        this.durationMinutes = durationMinutes;
        this.fxRate = fxRate;
        this.graceDays = graceDays;
        this.cost = cost;
        this.entityCode = entityCode;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getCost() {
        return cost;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public StatutoryReturnThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnThresholdStatus status) {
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

    public boolean canMoveTo(StatutoryReturnThresholdStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == StatutoryReturnThresholdStatus.REJECTED || next == StatutoryReturnThresholdStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == StatutoryReturnThresholdStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "statutory return threshold", code);
    }

    public double netLoad() {
        return Math.round(((double) graceDays + cost) * 100.0) / 100.0;
    }

    public StatutoryReturnThreshold copy() {
        return new StatutoryReturnThreshold(
                code,
                title,
                windowDays,
                durationMinutes,
                fxRate,
                graceDays,
                cost,
                entityCode,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
