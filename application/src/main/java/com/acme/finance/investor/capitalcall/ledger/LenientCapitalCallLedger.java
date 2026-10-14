package com.acme.finance.investor.capitalcall.ledger;

import com.acme.finance.kit.text.Text;

/** A lenient capital call ledger. Its code is unique within a tenant. */
public final class LenientCapitalCallLedger {
    private String code;
    private String name;
    private final boolean approved;
    private final String externalRef;
    private final String unit;
    private final String label;
    private final double amount;
    private LenientCapitalCallLedgerStatus status;

    public LenientCapitalCallLedger(
            String code,
            String name,
            boolean approved,
            String externalRef,
            String unit,
            String label,
            double amount,
            LenientCapitalCallLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.externalRef = externalRef;
        this.unit = unit;
        this.label = label;
        this.amount = amount;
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

    public boolean isApproved() {
        return approved;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getUnit() {
        return unit;
    }

    public String getLabel() {
        return label;
    }

    public double getAmount() {
        return amount;
    }

    public LenientCapitalCallLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCapitalCallLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientCapitalCallLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == LenientCapitalCallLedgerStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LenientCapitalCallLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient capital call ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return amount;
    }

    public LenientCapitalCallLedger copy() {
        return new LenientCapitalCallLedger(code, name, approved, externalRef, unit, label, amount, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
