package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a global spend limit override and its current status. */
public final class GlobalSpendLimitOverride {
    private String code;
    private final String label;
    private double taxRate;
    private final String invoiceRef;
    private final String channel;
    private final Map<String, String> attributes;
    private final String summary;
    private final String notes;
    private double amount;
    private final String country;
    private final int quantity;
    private GlobalSpendLimitOverrideStatus status;

    public GlobalSpendLimitOverride(
            String code,
            String label,
            double taxRate,
            String invoiceRef,
            String channel,
            Map<String, String> attributes,
            String summary,
            String notes,
            double amount,
            String country,
            int quantity,
            GlobalSpendLimitOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.taxRate = taxRate;
        this.invoiceRef = invoiceRef;
        this.channel = channel;
        this.attributes = attributes;
        this.summary = summary;
        this.notes = notes;
        this.amount = amount;
        this.country = country;
        this.quantity = quantity;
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

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getChannel() {
        return channel;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSummary() {
        return summary;
    }

    public String getNotes() {
        return notes;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCountry() {
        return country;
    }

    public int getQuantity() {
        return quantity;
    }

    public GlobalSpendLimitOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalSpendLimitOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalSpendLimitOverrideStatus next) {
        switch (status) {
            case CREATED -> {
                return next == GlobalSpendLimitOverrideStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == GlobalSpendLimitOverrideStatus.PUBLISHED || next == GlobalSpendLimitOverrideStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == GlobalSpendLimitOverrideStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(GlobalSpendLimitOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global spend limit override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedTotal() {
        return Math.round((double) quantity * amount * 100.0) / 100.0;
    }

    public GlobalSpendLimitOverride copy() {
        return new GlobalSpendLimitOverride(
                code,
                label,
                taxRate,
                invoiceRef,
                channel,
                attributes,
                summary,
                notes,
                amount,
                country,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
