package com.acme.finance.closeops.periodclose.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a period close preference and its current status. */
public final class PeriodClosePreference {
    private String code;
    private final String label;
    private int startsAt;
    private final int valueDate;
    private final double fxRate;
    private String unit;
    private final int limit;
    private final double amount;
    private final String entityCode;
    private PeriodClosePreferenceStatus status;

    public PeriodClosePreference(
            String code,
            String label,
            int startsAt,
            int valueDate,
            double fxRate,
            String unit,
            int limit,
            double amount,
            String entityCode,
            PeriodClosePreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.startsAt = startsAt;
        this.valueDate = valueDate;
        this.fxRate = fxRate;
        this.unit = unit;
        this.limit = limit;
        this.amount = amount;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getLimit() {
        return limit;
    }

    public double getAmount() {
        return amount;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public PeriodClosePreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodClosePreferenceStatus status) {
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

    public boolean canMoveTo(PeriodClosePreferenceStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PeriodClosePreferenceStatus.RESOLVED || next == PeriodClosePreferenceStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == PeriodClosePreferenceStatus.RESOLVED || next == PeriodClosePreferenceStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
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

    public void moveTo(PeriodClosePreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveValue() {
        return Math.round((double) startsAt * fxRate * 100.0) / 100.0;
    }

    public PeriodClosePreference copy() {
        return new PeriodClosePreference(
                code,
                label,
                startsAt,
                valueDate,
                fxRate,
                unit,
                limit,
                amount,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
