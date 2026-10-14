package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.text.Text;

/** The record of a accrual agreement and its current status. */
public final class AccrualAgreement {
    private final String code;
    private String name;
    private double budget;
    private double cost;
    private final int durationMinutes;
    private final String label;
    private AccrualAgreementStatus status;

    public AccrualAgreement(
            String code,
            String name,
            double budget,
            double cost,
            int durationMinutes,
            String label,
            AccrualAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.cost = cost;
        this.durationMinutes = durationMinutes;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getLabel() {
        return label;
    }

    public AccrualAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AccrualAgreementStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AccrualAgreementStatus.VALIDATED || next == AccrualAgreementStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == AccrualAgreementStatus.PUBLISHED || next == AccrualAgreementStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == AccrualAgreementStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AccrualAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public double weightedVolume() {
        return Math.round((double) durationMinutes * budget * 100.0) / 100.0;
    }

    public AccrualAgreement copy() {
        return new AccrualAgreement(code, name, budget, cost, durationMinutes, label, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
