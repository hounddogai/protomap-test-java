package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import com.acme.finance.kit.text.Text;

/** A fallback purchase card policy as the purchase card team keeps it. */
public final class FallbackPurchaseCardPolicy {
    private String code;
    private final String name;
    private double cost;
    private final double exposure;
    private final double interestRate;
    private int valueDate;
    private final int priority;
    private FallbackPurchaseCardPolicyStatus status;

    public FallbackPurchaseCardPolicy(
            String code,
            String name,
            double cost,
            double exposure,
            double interestRate,
            int valueDate,
            int priority,
            FallbackPurchaseCardPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.exposure = exposure;
        this.interestRate = interestRate;
        this.valueDate = valueDate;
        this.priority = priority;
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

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getExposure() {
        return exposure;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getPriority() {
        return priority;
    }

    public FallbackPurchaseCardPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackPurchaseCardPolicyStatus status) {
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

    public boolean canMoveTo(FallbackPurchaseCardPolicyStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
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

    public void moveTo(FallbackPurchaseCardPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback purchase card policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedExposure() {
        return Math.round(((double) valueDate - exposure) * 100.0) / 100.0;
    }

    public FallbackPurchaseCardPolicy copy() {
        return new FallbackPurchaseCardPolicy(code, name, cost, exposure, interestRate, valueDate, priority, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
