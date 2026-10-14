package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.text.Text;

/** The record of a billing threshold and its current status. */
public final class BillingThreshold {
    private String code;
    private String name;
    private double weight;
    private final double exposure;
    private final double amount;
    private BillingThresholdStatus status;

    public BillingThreshold(
            String code,
            String name,
            double weight,
            double exposure,
            double amount,
            BillingThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.exposure = exposure;
        this.amount = amount;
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

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getExposure() {
        return exposure;
    }

    public double getAmount() {
        return amount;
    }

    public BillingThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(BillingThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BillingThresholdStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == BillingThresholdStatus.DONE || next == BillingThresholdStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BillingThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "billing threshold", code);
    }

    public double netValue() {
        return Math.round((exposure - weight) * 100.0) / 100.0;
    }

    public BillingThreshold copy() {
        return new BillingThreshold(code, name, weight, exposure, amount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
