package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.text.Text;

/** One default policy breach forecast, with what the planners need to act on it. */
public final class DefaultPolicyBreachForecast {
    private String code;
    private String name;
    private final String invoiceRef;
    private double threshold;
    private final int batchSize;
    private DefaultPolicyBreachForecastStatus status;

    public DefaultPolicyBreachForecast(
            String code,
            String name,
            String invoiceRef,
            double threshold,
            int batchSize,
            DefaultPolicyBreachForecastStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.threshold = threshold;
        this.batchSize = batchSize;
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

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public DefaultPolicyBreachForecastStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultPolicyBreachForecastStatus status) {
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

    public boolean canMoveTo(DefaultPolicyBreachForecastStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DefaultPolicyBreachForecastStatus.CLOSED;
            }
            case PENDING -> {
                return next == DefaultPolicyBreachForecastStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == DefaultPolicyBreachForecastStatus.SUSPENDED || next == DefaultPolicyBreachForecastStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == DefaultPolicyBreachForecastStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DefaultPolicyBreachForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default policy breach forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveTotal() {
        return Math.round(((double) batchSize - threshold) * 100.0) / 100.0;
    }

    public DefaultPolicyBreachForecast copy() {
        return new DefaultPolicyBreachForecast(code, name, invoiceRef, threshold, batchSize, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
