package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.text.Text;

/** A pending bank statement entry. Its code is unique within a tenant. */
public final class PendingBankStatementEntry {
    private final String code;
    private final String name;
    private final double principal;
    private final String label;
    private final String counterparty;
    private PendingBankStatementEntryStatus status;

    public PendingBankStatementEntry(
            String code,
            String name,
            double principal,
            String label,
            String counterparty,
            PendingBankStatementEntryStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.label = label;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getLabel() {
        return label;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public PendingBankStatementEntryStatus getStatus() {
        return status;
    }

    public void setStatus(PendingBankStatementEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingBankStatementEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PendingBankStatementEntryStatus.REVOKED;
            }
            case GRANTED -> {
                return next == PendingBankStatementEntryStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingBankStatementEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending bank statement entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "pending bank statement entry", code);
    }

    public double measuredValue() {
        return principal;
    }

    public PendingBankStatementEntry copy() {
        return new PendingBankStatementEntry(code, name, principal, label, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
