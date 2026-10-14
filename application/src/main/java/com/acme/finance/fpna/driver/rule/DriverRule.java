package com.acme.finance.fpna.driver.rule;

import com.acme.finance.kit.text.Text;

/** The record of a driver rule and its current status. */
public final class DriverRule {
    private String code;
    private final String name;
    private String currency;
    private final String invoiceRef;
    private double threshold;
    private final String title;
    private DriverRuleStatus status;

    public DriverRule(
            String code,
            String name,
            String currency,
            String invoiceRef,
            double threshold,
            String title,
            DriverRuleStatus status) {
        this.code = code;
        this.name = name;
        this.currency = currency;
        this.invoiceRef = invoiceRef;
        this.threshold = threshold;
        this.title = title;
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

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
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

    public String getTitle() {
        return title;
    }

    public DriverRuleStatus getStatus() {
        return status;
    }

    public void setStatus(DriverRuleStatus status) {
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

    public boolean canMoveTo(DriverRuleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == DriverRuleStatus.WARMING || next == DriverRuleStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == DriverRuleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(DriverRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return threshold;
    }

    public DriverRule copy() {
        return new DriverRule(code, name, currency, invoiceRef, threshold, title, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
