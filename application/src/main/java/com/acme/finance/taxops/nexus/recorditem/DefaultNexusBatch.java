package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.text.Text;

/** A default nexus batch. Its code is unique within a tenant. */
public final class DefaultNexusBatch {
    private final String code;
    private final String label;
    private final double principal;
    private double minimum;
    private double budget;
    private final String title;
    private int capacity;
    private String currency;
    private final int limit;
    private DefaultNexusBatchStatus status;

    public DefaultNexusBatch(
            String code,
            String label,
            double principal,
            double minimum,
            double budget,
            String title,
            int capacity,
            String currency,
            int limit,
            DefaultNexusBatchStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.minimum = minimum;
        this.budget = budget;
        this.title = title;
        this.capacity = capacity;
        this.currency = currency;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getTitle() {
        return title;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getLimit() {
        return limit;
    }

    public DefaultNexusBatchStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultNexusBatchStatus status) {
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

    public boolean canMoveTo(DefaultNexusBatchStatus next) {
        switch (status) {
            case CREATED -> {
                return next == DefaultNexusBatchStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == DefaultNexusBatchStatus.PUBLISHED || next == DefaultNexusBatchStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == DefaultNexusBatchStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DefaultNexusBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default nexus batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedValue() {
        return Math.round((principal + budget) * 100.0) / 100.0;
    }

    public DefaultNexusBatch copy() {
        return new DefaultNexusBatch(code, label, principal, minimum, budget, title, capacity, currency, limit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
