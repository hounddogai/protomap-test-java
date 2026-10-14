package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.text.Text;

/** A amortization ledger as the amortization team keeps it. */
public final class AmortizationLedger {
    private final String code;
    private final String label;
    private final String costCenter;
    private final int priority;
    private final String currency;
    private AmortizationLedgerStatus status;

    public AmortizationLedger(
            String code,
            String label,
            String costCenter,
            int priority,
            String currency,
            AmortizationLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.priority = priority;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getPriority() {
        return priority;
    }

    public String getCurrency() {
        return currency;
    }

    public AmortizationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationLedgerStatus status) {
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

    public boolean canMoveTo(AmortizationLedgerStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AmortizationLedgerStatus.RESOLVED || next == AmortizationLedgerStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == AmortizationLedgerStatus.REOPENED || next == AmortizationLedgerStatus.ARCHIVED;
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

    public void moveTo(AmortizationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) priority;
    }

    public AmortizationLedger copy() {
        return new AmortizationLedger(code, label, costCenter, priority, currency, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
