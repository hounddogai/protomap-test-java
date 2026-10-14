package com.acme.finance.investor.allocation.allocationvariance;

import com.acme.finance.kit.text.Text;

/** A primary allocation variance as the allocation team keeps it. */
public final class PrimaryAllocationVariance {
    private String code;
    private String name;
    private final double rate;
    private double budget;
    private String label;
    private PrimaryAllocationVarianceStatus status;

    public PrimaryAllocationVariance(
            String code,
            String name,
            double rate,
            double budget,
            String label,
            PrimaryAllocationVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.budget = budget;
        this.label = label;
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

    public double getRate() {
        return rate;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public PrimaryAllocationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryAllocationVarianceStatus status) {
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

    public boolean canMoveTo(PrimaryAllocationVarianceStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PrimaryAllocationVarianceStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PrimaryAllocationVarianceStatus.REOPENED || next == PrimaryAllocationVarianceStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == PrimaryAllocationVarianceStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryAllocationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary allocation variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double netExposure() {
        return Math.round((rate - budget) * 100.0) / 100.0;
    }

    public PrimaryAllocationVariance copy() {
        return new PrimaryAllocationVariance(code, name, rate, budget, label, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
