package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.text.Text;

/** One cash position adjustment, with what the planners need to act on it. */
public final class CashPositionAdjustment {
    private final String code;
    private final String label;
    private int priority;
    private double cost;
    private final int sequence;
    private double maximum;
    private final int valueDate;
    private String segment;
    private final double budget;
    private final String reviewer;
    private final double interestRate;
    private CashPositionAdjustmentStatus status;

    public CashPositionAdjustment(
            String code,
            String label,
            int priority,
            double cost,
            int sequence,
            double maximum,
            int valueDate,
            String segment,
            double budget,
            String reviewer,
            double interestRate,
            CashPositionAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.cost = cost;
        this.sequence = sequence;
        this.maximum = maximum;
        this.valueDate = valueDate;
        this.segment = segment;
        this.budget = budget;
        this.reviewer = reviewer;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getSequence() {
        return sequence;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getBudget() {
        return budget;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public CashPositionAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionAdjustmentStatus status) {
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

    public boolean canMoveTo(CashPositionAdjustmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == CashPositionAdjustmentStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == CashPositionAdjustmentStatus.REOPENED;
            }
            case REOPENED -> {
                return next == CashPositionAdjustmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "cash position adjustment", code);
    }

    public double projectedValue() {
        return Math.round((cost - maximum) * 100.0) / 100.0;
    }

    public CashPositionAdjustment copy() {
        return new CashPositionAdjustment(
                code,
                label,
                priority,
                cost,
                sequence,
                maximum,
                valueDate,
                segment,
                budget,
                reviewer,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
