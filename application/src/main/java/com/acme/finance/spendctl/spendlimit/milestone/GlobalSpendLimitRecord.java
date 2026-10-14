package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.text.Text;

/** A global spend limit record as the spend limit team keeps it. */
public final class GlobalSpendLimitRecord {
    private final String code;
    private String label;
    private final double threshold;
    private String country;
    private double budget;
    private GlobalSpendLimitRecordStatus status;

    public GlobalSpendLimitRecord(
            String code,
            String label,
            double threshold,
            String country,
            double budget,
            GlobalSpendLimitRecordStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.country = country;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public GlobalSpendLimitRecordStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalSpendLimitRecordStatus status) {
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

    public boolean canMoveTo(GlobalSpendLimitRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == GlobalSpendLimitRecordStatus.REJECTED || next == GlobalSpendLimitRecordStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == GlobalSpendLimitRecordStatus.REJECTED || next == GlobalSpendLimitRecordStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == GlobalSpendLimitRecordStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(GlobalSpendLimitRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global spend limit record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "global spend limit record", code);
    }

    public double weightedValue() {
        return Math.round((threshold - budget) * 100.0) / 100.0;
    }

    public GlobalSpendLimitRecord copy() {
        return new GlobalSpendLimitRecord(code, label, threshold, country, budget, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
