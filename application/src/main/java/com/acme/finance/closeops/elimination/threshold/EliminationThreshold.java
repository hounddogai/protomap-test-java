package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.text.Text;

/** A elimination threshold as the elimination team keeps it. */
public final class EliminationThreshold {
    private final String code;
    private String name;
    private String phone;
    private int quantity;
    private int startsAt;
    private final double cost;
    private double weight;
    private EliminationThresholdStatus status;

    public EliminationThreshold(
            String code,
            String name,
            String phone,
            int quantity,
            int startsAt,
            double cost,
            double weight,
            EliminationThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.quantity = quantity;
        this.startsAt = startsAt;
        this.cost = cost;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public double getCost() {
        return cost;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public EliminationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationThresholdStatus status) {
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

    public boolean canMoveTo(EliminationThresholdStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == EliminationThresholdStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == EliminationThresholdStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == EliminationThresholdStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(EliminationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveTotal() {
        return Math.round((double) quantity * weight * 100.0) / 100.0;
    }

    public EliminationThreshold copy() {
        return new EliminationThreshold(code, name, phone, quantity, startsAt, cost, weight, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
