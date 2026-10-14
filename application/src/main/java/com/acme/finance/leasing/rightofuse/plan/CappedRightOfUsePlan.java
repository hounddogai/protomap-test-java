package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.text.Text;

/** A capped right of use plan. Its code is unique within a tenant. */
public final class CappedRightOfUsePlan {
    private final String code;
    private final String label;
    private final int quantity;
    private final double discount;
    private final double rate;
    private final boolean active;
    private final boolean pinned;
    private int updatedAt;
    private CappedRightOfUsePlanStatus status;

    public CappedRightOfUsePlan(
            String code,
            String label,
            int quantity,
            double discount,
            double rate,
            boolean active,
            boolean pinned,
            int updatedAt,
            CappedRightOfUsePlanStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.discount = discount;
        this.rate = rate;
        this.active = active;
        this.pinned = pinned;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getDiscount() {
        return discount;
    }

    public double getRate() {
        return rate;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public CappedRightOfUsePlanStatus getStatus() {
        return status;
    }

    public void setStatus(CappedRightOfUsePlanStatus status) {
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

    public boolean canMoveTo(CappedRightOfUsePlanStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CappedRightOfUsePlanStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == CappedRightOfUsePlanStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedRightOfUsePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped right of use plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "capped right of use plan", code);
    }

    public double projectedLoad() {
        return Math.round((discount + (double) quantity) * 100.0) / 100.0;
    }

    public CappedRightOfUsePlan copy() {
        return new CappedRightOfUsePlan(code, label, quantity, discount, rate, active, pinned, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
