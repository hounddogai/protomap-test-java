package com.acme.finance.cashmgmt.bankstatement.metric;

import com.acme.finance.kit.text.Text;

/** The record of a global bank statement metric and its current status. */
public final class GlobalBankStatementMetric {
    private final String code;
    private final String title;
    private final double budget;
    private final String reviewer;
    private final int durationMinutes;
    private final String unit;
    private GlobalBankStatementMetricStatus status;

    public GlobalBankStatementMetric(
            String code,
            String title,
            double budget,
            String reviewer,
            int durationMinutes,
            String unit,
            GlobalBankStatementMetricStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.reviewer = reviewer;
        this.durationMinutes = durationMinutes;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getUnit() {
        return unit;
    }

    public GlobalBankStatementMetricStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalBankStatementMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalBankStatementMetricStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == GlobalBankStatementMetricStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == GlobalBankStatementMetricStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == GlobalBankStatementMetricStatus.COMPLETED || next == GlobalBankStatementMetricStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalBankStatementMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global bank statement metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global bank statement metric", code);
    }

    public double effectiveValue() {
        return Math.round((budget - (double) durationMinutes) * 100.0) / 100.0;
    }

    public GlobalBankStatementMetric copy() {
        return new GlobalBankStatementMetric(code, title, budget, reviewer, durationMinutes, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
