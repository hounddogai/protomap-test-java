package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.kit.text.Text;

/** A receipt group as the receipt team keeps it. */
public final class ReceiptGroup {
    private final String code;
    private final String label;
    private final String currency;
    private final String country;
    private final String description;
    private final double budget;
    private final double maximum;
    private int expiresAt;
    private ReceiptGroupStatus status;

    public ReceiptGroup(
            String code,
            String label,
            String currency,
            String country,
            String description,
            double budget,
            double maximum,
            int expiresAt,
            ReceiptGroupStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.country = country;
        this.description = description;
        this.budget = budget;
        this.maximum = maximum;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCurrency() {
        return currency;
    }

    public String getCountry() {
        return country;
    }

    public String getDescription() {
        return description;
    }

    public double getBudget() {
        return budget;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public ReceiptGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptGroupStatus status) {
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

    public boolean canMoveTo(ReceiptGroupStatus next) {
        switch (status) {
            case NEW -> {
                return next == ReceiptGroupStatus.QUEUED || next == ReceiptGroupStatus.DONE;
            }
            case QUEUED -> {
                return next == ReceiptGroupStatus.DONE || next == ReceiptGroupStatus.FAILED;
            }
            case RUNNING -> {
                return next == ReceiptGroupStatus.DONE || next == ReceiptGroupStatus.FAILED;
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

    public void moveTo(ReceiptGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "receipt group", code);
    }

    public double projectedTotal() {
        return Math.round((budget - maximum) * 100.0) / 100.0;
    }

    public ReceiptGroup copy() {
        return new ReceiptGroup(code, label, currency, country, description, budget, maximum, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
