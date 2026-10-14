package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.text.Text;

/** One batched fund plan, with what the planners need to act on it. */
public final class BatchedFundPlan {
    private String code;
    private String label;
    private final double budget;
    private int valueDate;
    private final double fxRate;
    private BatchedFundPlanStatus status;

    public BatchedFundPlan(
            String code,
            String label,
            double budget,
            int valueDate,
            double fxRate,
            BatchedFundPlanStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.valueDate = valueDate;
        this.fxRate = fxRate;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getBudget() {
        return budget;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getFxRate() {
        return fxRate;
    }

    public BatchedFundPlanStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedFundPlanStatus status) {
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

    public boolean canMoveTo(BatchedFundPlanStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BatchedFundPlanStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedFundPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched fund plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round((budget - fxRate) * 100.0) / 100.0;
    }

    public BatchedFundPlan copy() {
        return new BatchedFundPlan(code, label, budget, valueDate, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
