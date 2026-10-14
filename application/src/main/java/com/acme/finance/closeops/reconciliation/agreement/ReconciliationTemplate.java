package com.acme.finance.closeops.reconciliation.agreement;

import com.acme.finance.kit.text.Text;

/** A reconciliation template. Its code is unique within a tenant. */
public final class ReconciliationTemplate {
    private final String code;
    private final String name;
    private final double interestRate;
    private final boolean approved;
    private final double budget;
    private final String counterparty;
    private ReconciliationTemplateStatus status;

    public ReconciliationTemplate(
            String code,
            String name,
            double interestRate,
            boolean approved,
            double budget,
            String counterparty,
            ReconciliationTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.interestRate = interestRate;
        this.approved = approved;
        this.budget = budget;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getBudget() {
        return budget;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public ReconciliationTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationTemplateStatus status) {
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

    public boolean canMoveTo(ReconciliationTemplateStatus next) {
        switch (status) {
            case NEW -> {
                return next == ReconciliationTemplateStatus.QUEUED || next == ReconciliationTemplateStatus.DONE;
            }
            case QUEUED -> {
                return next == ReconciliationTemplateStatus.RUNNING;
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

    public void moveTo(ReconciliationTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveVolume() {
        return Math.round(budget * interestRate * 100.0) / 100.0;
    }

    public ReconciliationTemplate copy() {
        return new ReconciliationTemplate(code, name, interestRate, approved, budget, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
