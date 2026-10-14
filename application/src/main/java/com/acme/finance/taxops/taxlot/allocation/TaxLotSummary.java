package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.kit.text.Text;

/** A tax lot summary as the tax lot team keeps it. */
public final class TaxLotSummary {
    private final String code;
    private final String label;
    private final String name;
    private final boolean visible;
    private final double budget;
    private final int retries;
    private final double floorValue;
    private TaxLotSummaryStatus status;

    public TaxLotSummary(
            String code,
            String label,
            String name,
            boolean visible,
            double budget,
            int retries,
            double floorValue,
            TaxLotSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.visible = visible;
        this.budget = budget;
        this.retries = retries;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getName() {
        return name;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getBudget() {
        return budget;
    }

    public int getRetries() {
        return retries;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public TaxLotSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotSummaryStatus status) {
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

    public boolean canMoveTo(TaxLotSummaryStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == TaxLotSummaryStatus.REOPENED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxLotSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveValue() {
        return Math.round((floorValue - (double) retries) * 100.0) / 100.0;
    }

    public TaxLotSummary copy() {
        return new TaxLotSummary(code, label, name, visible, budget, retries, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
