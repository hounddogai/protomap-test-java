package com.acme.finance.spendctl.purchasecard.quota;

import com.acme.finance.kit.text.Text;

/** A purchase card snapshot as the purchase card team keeps it. */
public final class PurchaseCardSnapshot {
    private final String code;
    private final String name;
    private final String fiscalPeriod;
    private final String counterparty;
    private final double taxRate;
    private PurchaseCardSnapshotStatus status;

    public PurchaseCardSnapshot(
            String code,
            String name,
            String fiscalPeriod,
            String counterparty,
            double taxRate,
            PurchaseCardSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.counterparty = counterparty;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public PurchaseCardSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardSnapshotStatus status) {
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

    public boolean canMoveTo(PurchaseCardSnapshotStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == PurchaseCardSnapshotStatus.SUSPENDED || next == PurchaseCardSnapshotStatus.CLOSED;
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

    public void moveTo(PurchaseCardSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return taxRate;
    }

    public PurchaseCardSnapshot copy() {
        return new PurchaseCardSnapshot(code, name, fiscalPeriod, counterparty, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
