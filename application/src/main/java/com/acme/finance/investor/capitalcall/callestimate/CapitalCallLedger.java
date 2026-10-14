package com.acme.finance.investor.capitalcall.callestimate;

import com.acme.finance.kit.text.Text;

/** A capital call ledger as the capital call team keeps it. */
public final class CapitalCallLedger {
    private final String code;
    private final String name;
    private final String country;
    private final double cost;
    private final double principal;
    private final double budget;
    private CapitalCallLedgerStatus status;

    public CapitalCallLedger(
            String code,
            String name,
            String country,
            double cost,
            double principal,
            double budget,
            CapitalCallLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.cost = cost;
        this.principal = principal;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public double getCost() {
        return cost;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getBudget() {
        return budget;
    }

    public CapitalCallLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallLedgerStatus status) {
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

    public boolean canMoveTo(CapitalCallLedgerStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CapitalCallLedgerStatus.RETIRED;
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

    public void moveTo(CapitalCallLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netExposure() {
        return Math.round(cost * principal * 100.0) / 100.0;
    }

    public CapitalCallLedger copy() {
        return new CapitalCallLedger(code, name, country, cost, principal, budget, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
