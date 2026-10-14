package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.text.Text;

/** One weighted billing quota, with what the planners need to act on it. */
public final class WeightedBillingQuota {
    private final String code;
    private final String name;
    private final int quantity;
    private String country;
    private double maximum;
    private final double taxRate;
    private final String counterparty;
    private final boolean archived;
    private final String segment;
    private final String unit;
    private final String label;
    private WeightedBillingQuotaStatus status;

    public WeightedBillingQuota(
            String code,
            String name,
            int quantity,
            String country,
            double maximum,
            double taxRate,
            String counterparty,
            boolean archived,
            String segment,
            String unit,
            String label,
            WeightedBillingQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.country = country;
        this.maximum = maximum;
        this.taxRate = taxRate;
        this.counterparty = counterparty;
        this.archived = archived;
        this.segment = segment;
        this.unit = unit;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getSegment() {
        return segment;
    }

    public String getUnit() {
        return unit;
    }

    public String getLabel() {
        return label;
    }

    public WeightedBillingQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedBillingQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedBillingQuotaStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedBillingQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted billing quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted billing quota", code);
    }

    public double netLoad() {
        return Math.round((taxRate + (double) quantity) * 100.0) / 100.0;
    }

    public WeightedBillingQuota copy() {
        return new WeightedBillingQuota(
                code,
                name,
                quantity,
                country,
                maximum,
                taxRate,
                counterparty,
                archived,
                segment,
                unit,
                label,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
