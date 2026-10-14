package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.text.Text;

/** A reconciliation summary. Its code is unique within a tenant. */
public final class ReconciliationSummary {
    private String code;
    private String name;
    private int graceDays;
    private final String counterparty;
    private String ledgerCode;
    private final boolean active;
    private double budget;
    private final String externalRef;
    private final double threshold;
    private ReconciliationSummaryStatus status;

    public ReconciliationSummary(
            String code,
            String name,
            int graceDays,
            String counterparty,
            String ledgerCode,
            boolean active,
            double budget,
            String externalRef,
            double threshold,
            ReconciliationSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.graceDays = graceDays;
        this.counterparty = counterparty;
        this.ledgerCode = ledgerCode;
        this.active = active;
        this.budget = budget;
        this.externalRef = externalRef;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public boolean isActive() {
        return active;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getThreshold() {
        return threshold;
    }

    public ReconciliationSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationSummaryStatus status) {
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

    public boolean canMoveTo(ReconciliationSummaryStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ReconciliationSummaryStatus.PUBLISHED || next == ReconciliationSummaryStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == ReconciliationSummaryStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedLoad() {
        return Math.round((budget - threshold) * 100.0) / 100.0;
    }

    public ReconciliationSummary copy() {
        return new ReconciliationSummary(
                code,
                name,
                graceDays,
                counterparty,
                ledgerCode,
                active,
                budget,
                externalRef,
                threshold,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
