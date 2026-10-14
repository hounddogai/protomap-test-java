package com.acme.finance.investor.nav.proposal;

import com.acme.finance.kit.text.Text;

/** A weighted nav entry as the nav team keeps it. */
public final class WeightedNavEntry {
    private final String code;
    private final String label;
    private final String fiscalPeriod;
    private final int quantity;
    private final double taxRate;
    private WeightedNavEntryStatus status;

    public WeightedNavEntry(
            String code,
            String label,
            String fiscalPeriod,
            int quantity,
            double taxRate,
            WeightedNavEntryStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.quantity = quantity;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public WeightedNavEntryStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedNavEntryStatus status) {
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

    public boolean canMoveTo(WeightedNavEntryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == WeightedNavEntryStatus.RUNNING || next == WeightedNavEntryStatus.DONE;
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

    public void moveTo(WeightedNavEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted nav entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedTotal() {
        return Math.round((taxRate + (double) quantity) * 100.0) / 100.0;
    }

    public WeightedNavEntry copy() {
        return new WeightedNavEntry(code, label, fiscalPeriod, quantity, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
