package com.acme.finance.credit.limitbreach.preference;

import com.acme.finance.kit.text.Text;

/** The record of a limit breach claim and its current status. */
public final class LimitBreachClaim {
    private String code;
    private String name;
    private int quantity;
    private double margin;
    private int expiresAt;
    private final String ownerId;
    private final double floorValue;
    private final double budget;
    private LimitBreachClaimStatus status;

    public LimitBreachClaim(
            String code,
            String name,
            int quantity,
            double margin,
            int expiresAt,
            String ownerId,
            double floorValue,
            double budget,
            LimitBreachClaimStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.margin = margin;
        this.expiresAt = expiresAt;
        this.ownerId = ownerId;
        this.floorValue = floorValue;
        this.budget = budget;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getBudget() {
        return budget;
    }

    public LimitBreachClaimStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachClaimStatus status) {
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

    public boolean canMoveTo(LimitBreachClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LimitBreachClaimStatus.ACTIVE || next == LimitBreachClaimStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == LimitBreachClaimStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == LimitBreachClaimStatus.SUSPENDED || next == LimitBreachClaimStatus.CLOSED;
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

    public void moveTo(LimitBreachClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedLoad() {
        return Math.round(((double) quantity + margin) * 100.0) / 100.0;
    }

    public LimitBreachClaim copy() {
        return new LimitBreachClaim(code, name, quantity, margin, expiresAt, ownerId, floorValue, budget, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
