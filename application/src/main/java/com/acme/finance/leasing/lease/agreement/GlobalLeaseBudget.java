package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.text.Text;

/** A global lease budget as the lease team keeps it. */
public final class GlobalLeaseBudget {
    private final String code;
    private String label;
    private final double budget;
    private int windowDays;
    private final double minimum;
    private final double ceiling;
    private final String counterparty;
    private GlobalLeaseBudgetStatus status;

    public GlobalLeaseBudget(
            String code,
            String label,
            double budget,
            int windowDays,
            double minimum,
            double ceiling,
            String counterparty,
            GlobalLeaseBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.windowDays = windowDays;
        this.minimum = minimum;
        this.ceiling = ceiling;
        this.counterparty = counterparty;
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

    public double getBudget() {
        return budget;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public GlobalLeaseBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalLeaseBudgetStatus status) {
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

    public boolean canMoveTo(GlobalLeaseBudgetStatus next) {
        switch (status) {
            case NEW -> {
                return next == GlobalLeaseBudgetStatus.QUEUED;
            }
            case QUEUED -> {
                return next == GlobalLeaseBudgetStatus.FAILED;
            }
            case RUNNING -> {
                return next == GlobalLeaseBudgetStatus.DONE || next == GlobalLeaseBudgetStatus.FAILED;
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

    public void moveTo(GlobalLeaseBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global lease budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedValue() {
        return Math.round(ceiling * budget * 100.0) / 100.0;
    }

    public GlobalLeaseBudget copy() {
        return new GlobalLeaseBudget(code, label, budget, windowDays, minimum, ceiling, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
