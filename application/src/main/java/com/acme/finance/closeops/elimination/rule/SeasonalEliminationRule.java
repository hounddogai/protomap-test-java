package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal elimination rule and its current status. */
public final class SeasonalEliminationRule {
    private final String code;
    private final String title;
    private final double interestRate;
    private final String label;
    private final String fiscalPeriod;
    private final int limit;
    private SeasonalEliminationRuleStatus status;

    public SeasonalEliminationRule(
            String code,
            String title,
            double interestRate,
            String label,
            String fiscalPeriod,
            int limit,
            SeasonalEliminationRuleStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getLimit() {
        return limit;
    }

    public SeasonalEliminationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalEliminationRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalEliminationRuleStatus next) {
        switch (status) {
            case NEW -> {
                return next == SeasonalEliminationRuleStatus.RUNNING || next == SeasonalEliminationRuleStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalEliminationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal elimination rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedVolume() {
        return Math.round((double) limit * interestRate * 100.0) / 100.0;
    }

    public SeasonalEliminationRule copy() {
        return new SeasonalEliminationRule(code, title, interestRate, label, fiscalPeriod, limit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
