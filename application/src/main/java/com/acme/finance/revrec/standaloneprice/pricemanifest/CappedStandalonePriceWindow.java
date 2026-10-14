package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.kit.text.Text;

/** The record of a capped standalone price window and its current status. */
public final class CappedStandalonePriceWindow {
    private final String code;
    private final String label;
    private final int priority;
    private final int capacity;
    private final int quantity;
    private final int batchSize;
    private CappedStandalonePriceWindowStatus status;

    public CappedStandalonePriceWindow(
            String code,
            String label,
            int priority,
            int capacity,
            int quantity,
            int batchSize,
            CappedStandalonePriceWindowStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.capacity = capacity;
        this.quantity = quantity;
        this.batchSize = batchSize;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getPriority() {
        return priority;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public CappedStandalonePriceWindowStatus getStatus() {
        return status;
    }

    public void setStatus(CappedStandalonePriceWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedStandalonePriceWindowStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CappedStandalonePriceWindowStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedStandalonePriceWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped standalone price window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedTotal() {
        return Math.round((double) batchSize * (double) quantity * 100.0) / 100.0;
    }

    public CappedStandalonePriceWindow copy() {
        return new CappedStandalonePriceWindow(code, label, priority, capacity, quantity, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
