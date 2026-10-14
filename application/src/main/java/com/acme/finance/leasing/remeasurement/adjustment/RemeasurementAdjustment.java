package com.acme.finance.leasing.remeasurement.adjustment;

import com.acme.finance.kit.text.Text;

/** A remeasurement adjustment. Its code is unique within a tenant. */
public final class RemeasurementAdjustment {
    private String code;
    private final String label;
    private final double interestRate;
    private final double ceiling;
    private final int retries;
    private final double cost;
    private int endsAt;
    private final int quantity;
    private final int expiresAt;
    private final boolean visible;
    private String currency;
    private RemeasurementAdjustmentStatus status;

    public RemeasurementAdjustment(
            String code,
            String label,
            double interestRate,
            double ceiling,
            int retries,
            double cost,
            int endsAt,
            int quantity,
            int expiresAt,
            boolean visible,
            String currency,
            RemeasurementAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.interestRate = interestRate;
        this.ceiling = ceiling;
        this.retries = retries;
        this.cost = cost;
        this.endsAt = endsAt;
        this.quantity = quantity;
        this.expiresAt = expiresAt;
        this.visible = visible;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getRetries() {
        return retries;
    }

    public double getCost() {
        return cost;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public RemeasurementAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementAdjustmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveLoad() {
        return Math.round((cost - ceiling) * 100.0) / 100.0;
    }

    public RemeasurementAdjustment copy() {
        return new RemeasurementAdjustment(
                code,
                label,
                interestRate,
                ceiling,
                retries,
                cost,
                endsAt,
                quantity,
                expiresAt,
                visible,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
