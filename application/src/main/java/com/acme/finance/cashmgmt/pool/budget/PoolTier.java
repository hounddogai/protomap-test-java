package com.acme.finance.cashmgmt.pool.budget;

import com.acme.finance.kit.text.Text;

/** A pool tier as the pool team keeps it. */
public final class PoolTier {
    private final String code;
    private final String label;
    private final double approvalLimit;
    private int expiresAt;
    private final double rate;
    private final int quantity;
    private PoolTierStatus status;

    public PoolTier(
            String code,
            String label,
            double approvalLimit,
            int expiresAt,
            double rate,
            int quantity,
            PoolTierStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.expiresAt = expiresAt;
        this.rate = rate;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getRate() {
        return rate;
    }

    public int getQuantity() {
        return quantity;
    }

    public PoolTierStatus getStatus() {
        return status;
    }

    public void setStatus(PoolTierStatus status) {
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

    public boolean canMoveTo(PoolTierStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PoolTierStatus.SCHEDULED || next == PoolTierStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == PoolTierStatus.COMPLETED || next == PoolTierStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == PoolTierStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PoolTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "pool tier", code);
    }

    public double weightedTotal() {
        return Math.round(((double) quantity - rate) * 100.0) / 100.0;
    }

    public PoolTier copy() {
        return new PoolTier(code, label, approvalLimit, expiresAt, rate, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
