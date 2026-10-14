package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.text.Text;

/** A regional billing budget. Its code is unique within a tenant. */
public final class RegionalBillingBudget {
    private String code;
    private final String title;
    private final int tenorDays;
    private final boolean archived;
    private double fxRate;
    private final double weight;
    private int endsAt;
    private String unit;
    private RegionalBillingBudgetStatus status;

    public RegionalBillingBudget(
            String code,
            String title,
            int tenorDays,
            boolean archived,
            double fxRate,
            double weight,
            int endsAt,
            String unit,
            RegionalBillingBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.tenorDays = tenorDays;
        this.archived = archived;
        this.fxRate = fxRate;
        this.weight = weight;
        this.endsAt = endsAt;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public double getWeight() {
        return weight;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public RegionalBillingBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalBillingBudgetStatus status) {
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

    public boolean canMoveTo(RegionalBillingBudgetStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RegionalBillingBudgetStatus.READY;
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
                return next == RegionalBillingBudgetStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RegionalBillingBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional billing budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedExposure() {
        return Math.round(((double) tenorDays + fxRate) * 100.0) / 100.0;
    }

    public RegionalBillingBudget copy() {
        return new RegionalBillingBudget(code, title, tenorDays, archived, fxRate, weight, endsAt, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
