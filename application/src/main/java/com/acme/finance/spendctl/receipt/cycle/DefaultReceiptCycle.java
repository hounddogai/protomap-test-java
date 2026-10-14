package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.text.Text;

/** A default receipt cycle as the receipt team keeps it. */
public final class DefaultReceiptCycle {
    private final String code;
    private final String label;
    private final boolean visible;
    private final int quantity;
    private final double cost;
    private final double floorValue;
    private DefaultReceiptCycleStatus status;

    public DefaultReceiptCycle(
            String code,
            String label,
            boolean visible,
            int quantity,
            double cost,
            double floorValue,
            DefaultReceiptCycleStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.quantity = quantity;
        this.cost = cost;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getCost() {
        return cost;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public DefaultReceiptCycleStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultReceiptCycleStatus status) {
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

    public boolean canMoveTo(DefaultReceiptCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == DefaultReceiptCycleStatus.ACTIVE || next == DefaultReceiptCycleStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == DefaultReceiptCycleStatus.SUSPENDED;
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

    public void moveTo(DefaultReceiptCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default receipt cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedTotal() {
        return Math.round((floorValue + cost) * 100.0) / 100.0;
    }

    public DefaultReceiptCycle copy() {
        return new DefaultReceiptCycle(code, label, visible, quantity, cost, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
