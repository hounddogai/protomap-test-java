package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.text.Text;

/** A global tax return ledger as the tax return team keeps it. */
public final class GlobalTaxReturnLedger {
    private String code;
    private final String label;
    private String ownerId;
    private final boolean pinned;
    private String fiscalPeriod;
    private final double principal;
    private double taxRate;
    private GlobalTaxReturnLedgerStatus status;

    public GlobalTaxReturnLedger(
            String code,
            String label,
            String ownerId,
            boolean pinned,
            String fiscalPeriod,
            double principal,
            double taxRate,
            GlobalTaxReturnLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.pinned = pinned;
        this.fiscalPeriod = fiscalPeriod;
        this.principal = principal;
        this.taxRate = taxRate;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public GlobalTaxReturnLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalTaxReturnLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalTaxReturnLedgerStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == GlobalTaxReturnLedgerStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == GlobalTaxReturnLedgerStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(GlobalTaxReturnLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global tax return ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "global tax return ledger", code);
    }

    public double netTotal() {
        return Math.round((taxRate - principal) * 100.0) / 100.0;
    }

    public GlobalTaxReturnLedger copy() {
        return new GlobalTaxReturnLedger(code, label, ownerId, pinned, fiscalPeriod, principal, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
