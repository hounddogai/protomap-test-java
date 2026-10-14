package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive capital call metric and its current status. */
public final class AdaptiveCapitalCallMetric {
    private String code;
    private final String title;
    private String country;
    private String currency;
    private final String description;
    private int quantity;
    private AdaptiveCapitalCallMetricStatus status;

    public AdaptiveCapitalCallMetric(
            String code,
            String title,
            String country,
            String currency,
            String description,
            int quantity,
            AdaptiveCapitalCallMetricStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.currency = currency;
        this.description = description;
        this.quantity = quantity;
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

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getDescription() {
        return description;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public AdaptiveCapitalCallMetricStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveCapitalCallMetricStatus status) {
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

    public boolean canMoveTo(AdaptiveCapitalCallMetricStatus next) {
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
                    case REJECTED, WITHDRAWN -> {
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

    public void moveTo(AdaptiveCapitalCallMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive capital call metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public AdaptiveCapitalCallMetric copy() {
        return new AdaptiveCapitalCallMetric(code, title, country, currency, description, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
