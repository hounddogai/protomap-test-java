package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a global vendor spend bundle and its current status. */
public final class GlobalVendorSpendBundle {
    private final String code;
    private String title;
    private int quantity;
    private final String currency;
    private double cost;
    private final boolean active;
    private final double weight;
    private double fxRate;
    private String summary;
    private final int valueDate;
    private GlobalVendorSpendBundleStatus status;

    public GlobalVendorSpendBundle(
            String code,
            String title,
            int quantity,
            String currency,
            double cost,
            boolean active,
            double weight,
            double fxRate,
            String summary,
            int valueDate,
            GlobalVendorSpendBundleStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.currency = currency;
        this.cost = cost;
        this.active = active;
        this.weight = weight;
        this.fxRate = fxRate;
        this.summary = summary;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getCurrency() {
        return currency;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public boolean isActive() {
        return active;
    }

    public double getWeight() {
        return weight;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public int getValueDate() {
        return valueDate;
    }

    public GlobalVendorSpendBundleStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalVendorSpendBundleStatus status) {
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

    public boolean canMoveTo(GlobalVendorSpendBundleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == GlobalVendorSpendBundleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(GlobalVendorSpendBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global vendor spend bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedLoad() {
        return Math.round((cost - (double) quantity) * 100.0) / 100.0;
    }

    public GlobalVendorSpendBundle copy() {
        return new GlobalVendorSpendBundle(
                code,
                title,
                quantity,
                currency,
                cost,
                active,
                weight,
                fxRate,
                summary,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
