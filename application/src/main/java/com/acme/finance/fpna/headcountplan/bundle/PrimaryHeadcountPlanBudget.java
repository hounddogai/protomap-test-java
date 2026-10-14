package com.acme.finance.fpna.headcountplan.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a primary headcount plan budget and its current status. */
public final class PrimaryHeadcountPlanBudget {
    private final String code;
    private final String label;
    private String ownerId;
    private double minimum;
    private final double cost;
    private PrimaryHeadcountPlanBudgetStatus status;

    public PrimaryHeadcountPlanBudget(
            String code,
            String label,
            String ownerId,
            double minimum,
            double cost,
            PrimaryHeadcountPlanBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.minimum = minimum;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getCost() {
        return cost;
    }

    public PrimaryHeadcountPlanBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryHeadcountPlanBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryHeadcountPlanBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PrimaryHeadcountPlanBudgetStatus.REVOKED || next == PrimaryHeadcountPlanBudgetStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryHeadcountPlanBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary headcount plan budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "primary headcount plan budget", code);
    }

    public double weightedExposure() {
        return Math.round(cost * minimum * 100.0) / 100.0;
    }

    public PrimaryHeadcountPlanBudget copy() {
        return new PrimaryHeadcountPlanBudget(code, label, ownerId, minimum, cost, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
