package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.text.Text;

/** The record of a batched spend limit slot and its current status. */
public final class BatchedSpendLimitSlot {
    private String code;
    private final String name;
    private final double fxRate;
    private int capacity;
    private final String description;
    private final boolean visible;
    private String ownerId;
    private BatchedSpendLimitSlotStatus status;

    public BatchedSpendLimitSlot(
            String code,
            String name,
            double fxRate,
            int capacity,
            String description,
            boolean visible,
            String ownerId,
            BatchedSpendLimitSlotStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.capacity = capacity;
        this.description = description;
        this.visible = visible;
        this.ownerId = ownerId;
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

    public double getFxRate() {
        return fxRate;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getDescription() {
        return description;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public BatchedSpendLimitSlotStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedSpendLimitSlotStatus status) {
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

    public boolean canMoveTo(BatchedSpendLimitSlotStatus next) {
        switch (status) {
            case IDLE -> {
                return next == BatchedSpendLimitSlotStatus.DRAINING || next == BatchedSpendLimitSlotStatus.STOPPED;
            }
            case WARMING -> {
                return next == BatchedSpendLimitSlotStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == BatchedSpendLimitSlotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BatchedSpendLimitSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched spend limit slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round(((double) capacity + fxRate) * 100.0) / 100.0;
    }

    public BatchedSpendLimitSlot copy() {
        return new BatchedSpendLimitSlot(code, name, fxRate, capacity, description, visible, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
