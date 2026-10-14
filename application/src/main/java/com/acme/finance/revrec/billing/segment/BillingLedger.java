package com.acme.finance.revrec.billing.segment;

import com.acme.finance.kit.text.Text;

/** A billing ledger. Its code is unique within a tenant. */
public final class BillingLedger {
    private final String code;
    private final String label;
    private double floorValue;
    private final boolean visible;
    private int expiresAt;
    private final double interestRate;
    private final String category;
    private BillingLedgerStatus status;

    public BillingLedger(
            String code,
            String label,
            double floorValue,
            boolean visible,
            int expiresAt,
            double interestRate,
            String category,
            BillingLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.floorValue = floorValue;
        this.visible = visible;
        this.expiresAt = expiresAt;
        this.interestRate = interestRate;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getCategory() {
        return category;
    }

    public BillingLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(BillingLedgerStatus status) {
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

    public boolean canMoveTo(BillingLedgerStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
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
                return next == BillingLedgerStatus.REOPENED || next == BillingLedgerStatus.ARCHIVED;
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

    public void moveTo(BillingLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveExposure() {
        return Math.round(((double) expiresAt - floorValue) * 100.0) / 100.0;
    }

    public BillingLedger copy() {
        return new BillingLedger(code, label, floorValue, visible, expiresAt, interestRate, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
