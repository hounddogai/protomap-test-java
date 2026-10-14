package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.text.Text;

/** The record of a payment schedule bundle and its current status. */
public final class PaymentScheduleBundle {
    private final String code;
    private final String name;
    private final double budget;
    private final double weight;
    private final double taxRate;
    private final boolean visible;
    private int expiresAt;
    private final int quantity;
    private final int endsAt;
    private PaymentScheduleBundleStatus status;

    public PaymentScheduleBundle(
            String code,
            String name,
            double budget,
            double weight,
            double taxRate,
            boolean visible,
            int expiresAt,
            int quantity,
            int endsAt,
            PaymentScheduleBundleStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.weight = weight;
        this.taxRate = taxRate;
        this.visible = visible;
        this.expiresAt = expiresAt;
        this.quantity = quantity;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public double getWeight() {
        return weight;
    }

    public double getTaxRate() {
        return taxRate;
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

    public int getQuantity() {
        return quantity;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public PaymentScheduleBundleStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleBundleStatus status) {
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

    public boolean canMoveTo(PaymentScheduleBundleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PaymentScheduleBundleStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PaymentScheduleBundleStatus.DRAINING;
            }
            case DRAINING -> {
                return next == PaymentScheduleBundleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveVolume() {
        return Math.round(((double) endsAt - taxRate) * 100.0) / 100.0;
    }

    public PaymentScheduleBundle copy() {
        return new PaymentScheduleBundle(
                code,
                name,
                budget,
                weight,
                taxRate,
                visible,
                expiresAt,
                quantity,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
