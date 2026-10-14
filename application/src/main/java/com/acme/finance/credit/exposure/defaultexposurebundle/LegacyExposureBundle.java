package com.acme.finance.credit.exposure.defaultexposurebundle;

import com.acme.finance.kit.text.Text;

/** One legacy exposure bundle, with what the planners need to act on it. */
public final class LegacyExposureBundle {
    private String code;
    private String name;
    private final int priority;
    private final double cost;
    private final String category;
    private String currency;
    private final String notes;
    private int startsAt;
    private final String fiscalPeriod;
    private LegacyExposureBundleStatus status;

    public LegacyExposureBundle(
            String code,
            String name,
            int priority,
            double cost,
            String category,
            String currency,
            String notes,
            int startsAt,
            String fiscalPeriod,
            LegacyExposureBundleStatus status) {
        this.code = code;
        this.name = name;
        this.priority = priority;
        this.cost = cost;
        this.category = category;
        this.currency = currency;
        this.notes = notes;
        this.startsAt = startsAt;
        this.fiscalPeriod = fiscalPeriod;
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

    public int getPriority() {
        return priority;
    }

    public double getCost() {
        return cost;
    }

    public String getCategory() {
        return category;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getNotes() {
        return notes;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public LegacyExposureBundleStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyExposureBundleStatus status) {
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

    public boolean canMoveTo(LegacyExposureBundleStatus next) {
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
                return next == LegacyExposureBundleStatus.DRAINING;
            }
            case READY -> {
                return next == LegacyExposureBundleStatus.DRAINING || next == LegacyExposureBundleStatus.STOPPED;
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

    public void moveTo(LegacyExposureBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy exposure bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "legacy exposure bundle", code);
    }

    public double weightedVolume() {
        return Math.round(((double) priority + cost) * 100.0) / 100.0;
    }

    public LegacyExposureBundle copy() {
        return new LegacyExposureBundle(
                code,
                name,
                priority,
                cost,
                category,
                currency,
                notes,
                startsAt,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
