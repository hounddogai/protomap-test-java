package com.acme.finance.taxops.provision.preference;

import com.acme.finance.kit.text.Text;

/** A provision forecast. Its code is unique within a tenant. */
public final class ProvisionForecast {
    private String code;
    private String title;
    private final String currency;
    private String invoiceRef;
    private final double discount;
    private final double cost;
    private final int windowDays;
    private final boolean visible;
    private final double amount;
    private final double budget;
    private ProvisionForecastStatus status;

    public ProvisionForecast(
            String code,
            String title,
            String currency,
            String invoiceRef,
            double discount,
            double cost,
            int windowDays,
            boolean visible,
            double amount,
            double budget,
            ProvisionForecastStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.invoiceRef = invoiceRef;
        this.discount = discount;
        this.cost = cost;
        this.windowDays = windowDays;
        this.visible = visible;
        this.amount = amount;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCurrency() {
        return currency;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public double getDiscount() {
        return discount;
    }

    public double getCost() {
        return cost;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getAmount() {
        return amount;
    }

    public double getBudget() {
        return budget;
    }

    public ProvisionForecastStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ProvisionForecastStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == ProvisionForecastStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ProvisionForecastStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedExposure() {
        return Math.round((double) windowDays * budget * 100.0) / 100.0;
    }

    public ProvisionForecast copy() {
        return new ProvisionForecast(
                code,
                title,
                currency,
                invoiceRef,
                discount,
                cost,
                windowDays,
                visible,
                amount,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
