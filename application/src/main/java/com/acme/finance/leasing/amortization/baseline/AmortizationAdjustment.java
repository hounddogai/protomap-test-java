package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.text.Text;

/** A amortization adjustment. Its code is unique within a tenant. */
public final class AmortizationAdjustment {
    private final String code;
    private final String label;
    private String category;
    private final boolean active;
    private int expiresAt;
    private final double ceiling;
    private double taxRate;
    private String source;
    private final int limit;
    private final String externalRef;
    private final String currency;
    private AmortizationAdjustmentStatus status;

    public AmortizationAdjustment(
            String code,
            String label,
            String category,
            boolean active,
            int expiresAt,
            double ceiling,
            double taxRate,
            String source,
            int limit,
            String externalRef,
            String currency,
            AmortizationAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.active = active;
        this.expiresAt = expiresAt;
        this.ceiling = ceiling;
        this.taxRate = taxRate;
        this.source = source;
        this.limit = limit;
        this.externalRef = externalRef;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public boolean isActive() {
        return active;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getLimit() {
        return limit;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getCurrency() {
        return currency;
    }

    public AmortizationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationAdjustmentStatus status) {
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

    public boolean canMoveTo(AmortizationAdjustmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == AmortizationAdjustmentStatus.REVOKED || next == AmortizationAdjustmentStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == AmortizationAdjustmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AmortizationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveValue() {
        return Math.round((ceiling + (double) expiresAt) * 100.0) / 100.0;
    }

    public AmortizationAdjustment copy() {
        return new AmortizationAdjustment(
                code,
                label,
                category,
                active,
                expiresAt,
                ceiling,
                taxRate,
                source,
                limit,
                externalRef,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
