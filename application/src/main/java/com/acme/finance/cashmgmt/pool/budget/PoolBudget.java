package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.text.Text;

/** A pool budget as the pool team keeps it. */
public final class PoolBudget {
    private String code;
    private String label;
    private final double amount;
    private final int limit;
    private String counterparty;
    private final double weight;
    private final double maximum;
    private final String invoiceRef;
    private PoolBudgetStatus status;

    public PoolBudget(
            String code,
            String label,
            double amount,
            int limit,
            String counterparty,
            double weight,
            double maximum,
            String invoiceRef,
            PoolBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.limit = limit;
        this.counterparty = counterparty;
        this.weight = weight;
        this.maximum = maximum;
        this.invoiceRef = invoiceRef;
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

    public double getAmount() {
        return amount;
    }

    public int getLimit() {
        return limit;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getWeight() {
        return weight;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public PoolBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(PoolBudgetStatus status) {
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

    public boolean canMoveTo(PoolBudgetStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == PoolBudgetStatus.REOPENED;
            }
            case REOPENED -> {
                return next == PoolBudgetStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PoolBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedVolume() {
        return Math.round((amount - (double) limit) * 100.0) / 100.0;
    }

    public PoolBudget copy() {
        return new PoolBudget(code, label, amount, limit, counterparty, weight, maximum, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
