package com.acme.finance.leasing.lease.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a lease ledger and its current status. */
public final class LeaseLedger {
    private String code;
    private String name;
    private final String ledgerCode;
    private String unit;
    private int updatedAt;
    private LeaseLedgerStatus status;

    public LeaseLedger(
            String code,
            String name,
            String ledgerCode,
            String unit,
            int updatedAt,
            LeaseLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.unit = unit;
        this.updatedAt = updatedAt;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LeaseLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseLedgerStatus status) {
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

    public boolean canMoveTo(LeaseLedgerStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LeaseLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return (double) updatedAt;
    }

    public LeaseLedger copy() {
        return new LeaseLedger(code, name, ledgerCode, unit, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
