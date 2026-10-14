package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.text.Text;

/** A default payment schedule budget as the payment schedule team keeps it. */
public final class DefaultPaymentScheduleBudget {
    private final String code;
    private final String name;
    private final String unit;
    private final double exposure;
    private final double amount;
    private final String source;
    private int createdAt;
    private DefaultPaymentScheduleBudgetStatus status;

    public DefaultPaymentScheduleBudget(
            String code,
            String name,
            String unit,
            double exposure,
            double amount,
            String source,
            int createdAt,
            DefaultPaymentScheduleBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.exposure = exposure;
        this.amount = amount;
        this.source = source;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public double getExposure() {
        return exposure;
    }

    public double getAmount() {
        return amount;
    }

    public String getSource() {
        return source;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public DefaultPaymentScheduleBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultPaymentScheduleBudgetStatus status) {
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

    public boolean canMoveTo(DefaultPaymentScheduleBudgetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == DefaultPaymentScheduleBudgetStatus.DONE || next == DefaultPaymentScheduleBudgetStatus.FAILED;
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

    public void moveTo(DefaultPaymentScheduleBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default payment schedule budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "default payment schedule budget", code);
    }

    public double adjustedValue() {
        return Math.round((double) createdAt * exposure * 100.0) / 100.0;
    }

    public DefaultPaymentScheduleBudget copy() {
        return new DefaultPaymentScheduleBudget(code, name, unit, exposure, amount, source, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
