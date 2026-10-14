package com.acme.finance.regreport.filing.summary;

import com.acme.finance.kit.text.Text;

/** The record of a filing summary and its current status. */
public final class FilingSummary {
    private String code;
    private String name;
    private final String invoiceRef;
    private final int quantity;
    private final double budget;
    private String currency;
    private FilingSummaryStatus status;

    public FilingSummary(
            String code,
            String name,
            String invoiceRef,
            int quantity,
            double budget,
            String currency,
            FilingSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.quantity = quantity;
        this.budget = budget;
        this.currency = currency;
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

    public int getQuantity() {
        return quantity;
    }

    public double getBudget() {
        return budget;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public FilingSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(FilingSummaryStatus status) {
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

    public boolean canMoveTo(FilingSummaryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == FilingSummaryStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(FilingSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveVolume() {
        return Math.round(budget * (double) quantity * 100.0) / 100.0;
    }

    public FilingSummary copy() {
        return new FilingSummary(code, name, invoiceRef, quantity, budget, currency, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
