package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.text.Text;

/** The record of a spend limit schedule and its current status. */
public final class SpendLimitSchedule {
    private String code;
    private final String label;
    private final double principal;
    private double budget;
    private double interestRate;
    private SpendLimitScheduleStatus status;

    public SpendLimitSchedule(
            String code,
            String label,
            double principal,
            double budget,
            double interestRate,
            SpendLimitScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.budget = budget;
        this.interestRate = interestRate;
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

    public double getPrincipal() {
        return principal;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public SpendLimitScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitScheduleStatus status) {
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

    public boolean canMoveTo(SpendLimitScheduleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SpendLimitScheduleStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "spend limit schedule", code);
    }

    public double weightedTotal() {
        return Math.round(budget * interestRate * 100.0) / 100.0;
    }

    public SpendLimitSchedule copy() {
        return new SpendLimitSchedule(code, label, principal, budget, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
