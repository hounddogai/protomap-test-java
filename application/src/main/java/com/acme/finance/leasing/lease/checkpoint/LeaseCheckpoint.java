package com.acme.finance.leasing.lease.checkpoint;

import com.acme.finance.kit.text.Text;

/** A lease checkpoint as the lease team keeps it. */
public final class LeaseCheckpoint {
    private final String code;
    private final String name;
    private final double discount;
    private final int capacity;
    private final double maximum;
    private final double amount;
    private final int windowDays;
    private LeaseCheckpointStatus status;

    public LeaseCheckpoint(
            String code,
            String name,
            double discount,
            int capacity,
            double maximum,
            double amount,
            int windowDays,
            LeaseCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.capacity = capacity;
        this.maximum = maximum;
        this.amount = amount;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getAmount() {
        return amount;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public LeaseCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseCheckpointStatus status) {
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

    public boolean canMoveTo(LeaseCheckpointStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LeaseCheckpointStatus.ACTIVE || next == LeaseCheckpointStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(LeaseCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedValue() {
        return Math.round(((double) windowDays - amount) * 100.0) / 100.0;
    }

    public LeaseCheckpoint copy() {
        return new LeaseCheckpoint(code, name, discount, capacity, maximum, amount, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
