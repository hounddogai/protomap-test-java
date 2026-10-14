package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.text.Text;

/** The record of a tax return cycle and its current status. */
public final class TaxReturnCycle {
    private final String code;
    private final String title;
    private final double floorValue;
    private final String label;
    private final double budget;
    private TaxReturnCycleStatus status;

    public TaxReturnCycle(
            String code,
            String title,
            double floorValue,
            String label,
            double budget,
            TaxReturnCycleStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.label = label;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getLabel() {
        return label;
    }

    public double getBudget() {
        return budget;
    }

    public TaxReturnCycleStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, title);
    }

    public double projectedVolume() {
        return Math.round((budget + floorValue) * 100.0) / 100.0;
    }

    public TaxReturnCycle copy() {
        return new TaxReturnCycle(code, title, floorValue, label, budget, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
