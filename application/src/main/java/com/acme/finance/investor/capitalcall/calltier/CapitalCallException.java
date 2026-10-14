package com.acme.finance.investor.capitalcall.calltier;

import com.acme.finance.kit.text.Text;

/** A capital call exception. Its code is unique within a tenant. */
public final class CapitalCallException {
    private String code;
    private String name;
    private final double rate;
    private int quantity;
    private final String category;
    private String ledgerCode;
    private int createdAt;
    private final double fxRate;
    private CapitalCallExceptionStatus status;

    public CapitalCallException(
            String code,
            String name,
            double rate,
            int quantity,
            String category,
            String ledgerCode,
            int createdAt,
            double fxRate,
            CapitalCallExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.rate = rate;
        this.quantity = quantity;
        this.category = category;
        this.ledgerCode = ledgerCode;
        this.createdAt = createdAt;
        this.fxRate = fxRate;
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

    public double getRate() {
        return rate;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCategory() {
        return category;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public CapitalCallExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallExceptionStatus status) {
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

    public boolean canMoveTo(CapitalCallExceptionStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == CapitalCallExceptionStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == CapitalCallExceptionStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == CapitalCallExceptionStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netVolume() {
        return Math.round(((double) quantity - rate) * 100.0) / 100.0;
    }

    public CapitalCallException copy() {
        return new CapitalCallException(code, name, rate, quantity, category, ledgerCode, createdAt, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
