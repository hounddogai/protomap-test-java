package com.acme.finance.investor.commitment.snapshot;

import com.acme.finance.kit.text.Text;

/** The record of a commitment bundle and its current status. */
public final class CommitmentBundle {
    private final String code;
    private final String name;
    private String ledgerCode;
    private int updatedAt;
    private final int tenorDays;
    private final double amount;
    private String invoiceRef;
    private final String unit;
    private CommitmentBundleStatus status;

    public CommitmentBundle(
            String code,
            String name,
            String ledgerCode,
            int updatedAt,
            int tenorDays,
            double amount,
            String invoiceRef,
            String unit,
            CommitmentBundleStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.updatedAt = updatedAt;
        this.tenorDays = tenorDays;
        this.amount = amount;
        this.invoiceRef = invoiceRef;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getAmount() {
        return amount;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getUnit() {
        return unit;
    }

    public CommitmentBundleStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentBundleStatus status) {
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

    public boolean canMoveTo(CommitmentBundleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == CommitmentBundleStatus.REVOKED || next == CommitmentBundleStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == CommitmentBundleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netValue() {
        return Math.round((amount - (double) updatedAt) * 100.0) / 100.0;
    }

    public CommitmentBundle copy() {
        return new CommitmentBundle(code, name, ledgerCode, updatedAt, tenorDays, amount, invoiceRef, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
