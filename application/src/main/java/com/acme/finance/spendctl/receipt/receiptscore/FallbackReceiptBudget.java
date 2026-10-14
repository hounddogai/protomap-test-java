package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.text.Text;

/** A fallback receipt budget as the receipt team keeps it. */
public final class FallbackReceiptBudget {
    private final String code;
    private String label;
    private final String ownerId;
    private final int sequence;
    private double floorValue;
    private int capacity;
    private final String entityCode;
    private final int limit;
    private FallbackReceiptBudgetStatus status;

    public FallbackReceiptBudget(
            String code,
            String label,
            String ownerId,
            int sequence,
            double floorValue,
            int capacity,
            String entityCode,
            int limit,
            FallbackReceiptBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.sequence = sequence;
        this.floorValue = floorValue;
        this.capacity = capacity;
        this.entityCode = entityCode;
        this.limit = limit;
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

    public String getOwnerId() {
        return ownerId;
    }

    public int getSequence() {
        return sequence;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getLimit() {
        return limit;
    }

    public FallbackReceiptBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackReceiptBudgetStatus status) {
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

    public boolean canMoveTo(FallbackReceiptBudgetStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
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
                return next == FallbackReceiptBudgetStatus.REOPENED || next == FallbackReceiptBudgetStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == FallbackReceiptBudgetStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(FallbackReceiptBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback receipt budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback receipt budget", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) capacity + (double) limit) * 100.0) / 100.0;
    }

    public FallbackReceiptBudget copy() {
        return new FallbackReceiptBudget(
                code,
                label,
                ownerId,
                sequence,
                floorValue,
                capacity,
                entityCode,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
