package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.text.Text;

/** The record of a policy breach mapping and its current status. */
public final class PolicyBreachMapping {
    private final String code;
    private final String title;
    private final String label;
    private final double budget;
    private final int limit;
    private final double cost;
    private final String invoiceRef;
    private PolicyBreachMappingStatus status;

    public PolicyBreachMapping(
            String code,
            String title,
            String label,
            double budget,
            int limit,
            double cost,
            String invoiceRef,
            PolicyBreachMappingStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.budget = budget;
        this.limit = limit;
        this.cost = cost;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLabel() {
        return label;
    }

    public double getBudget() {
        return budget;
    }

    public int getLimit() {
        return limit;
    }

    public double getCost() {
        return cost;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public PolicyBreachMappingStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachMappingStatus status) {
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

    public boolean canMoveTo(PolicyBreachMappingStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PolicyBreachMappingStatus.SUSPENDED || next == PolicyBreachMappingStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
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

    public void moveTo(PolicyBreachMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedLoad() {
        return Math.round((cost - budget) * 100.0) / 100.0;
    }

    public PolicyBreachMapping copy() {
        return new PolicyBreachMapping(code, title, label, budget, limit, cost, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
