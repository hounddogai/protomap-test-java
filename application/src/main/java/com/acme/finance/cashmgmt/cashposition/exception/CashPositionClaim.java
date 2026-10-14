package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.text.Text;

/** A cash position claim. Its code is unique within a tenant. */
public final class CashPositionClaim {
    private final String code;
    private String label;
    private double exposure;
    private double discount;
    private final double amount;
    private int batchSize;
    private final int windowDays;
    private final int limit;
    private final int attempts;
    private CashPositionClaimStatus status;

    public CashPositionClaim(
            String code,
            String label,
            double exposure,
            double discount,
            double amount,
            int batchSize,
            int windowDays,
            int limit,
            int attempts,
            CashPositionClaimStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.discount = discount;
        this.amount = amount;
        this.batchSize = batchSize;
        this.windowDays = windowDays;
        this.limit = limit;
        this.attempts = attempts;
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

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getAmount() {
        return amount;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getLimit() {
        return limit;
    }

    public int getAttempts() {
        return attempts;
    }

    public CashPositionClaimStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionClaimStatus status) {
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

    public boolean canMoveTo(CashPositionClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CashPositionClaimStatus.PENDING;
            }
            case PENDING -> {
                return next == CashPositionClaimStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == CashPositionClaimStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedLoad() {
        return Math.round(discount * (double) limit * 100.0) / 100.0;
    }

    public CashPositionClaim copy() {
        return new CashPositionClaim(
                code,
                label,
                exposure,
                discount,
                amount,
                batchSize,
                windowDays,
                limit,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
