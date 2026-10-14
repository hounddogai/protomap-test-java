package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.text.Text;

/** The record of a liquidity agreement and its current status. */
public final class LiquidityAgreement {
    private final String code;
    private String label;
    private double discount;
    private final String contactEmail;
    private final int attempts;
    private final boolean visible;
    private final int quantity;
    private String counterparty;
    private final String ledgerCode;
    private LiquidityAgreementStatus status;

    public LiquidityAgreement(
            String code,
            String label,
            double discount,
            String contactEmail,
            int attempts,
            boolean visible,
            int quantity,
            String counterparty,
            String ledgerCode,
            LiquidityAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.discount = discount;
        this.contactEmail = contactEmail;
        this.attempts = attempts;
        this.visible = visible;
        this.quantity = quantity;
        this.counterparty = counterparty;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public LiquidityAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LiquidityAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LiquidityAgreementStatus.READY || next == LiquidityAgreementStatus.DRAINING;
            }
            case WARMING -> {
                return next == LiquidityAgreementStatus.READY || next == LiquidityAgreementStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == LiquidityAgreementStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round(((double) quantity + (double) attempts) * 100.0) / 100.0;
    }

    public LiquidityAgreement copy() {
        return new LiquidityAgreement(
                code,
                label,
                discount,
                contactEmail,
                attempts,
                visible,
                quantity,
                counterparty,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
