package com.acme.finance.leasing.amortization.group;

import com.acme.finance.kit.text.Text;

/** The record of a amortization quota and its current status. */
public final class AmortizationQuota {
    private String code;
    private String label;
    private final int valueDate;
    private int expiresAt;
    private final String category;
    private String invoiceRef;
    private final String notes;
    private int endsAt;
    private final int graceDays;
    private final double discount;
    private final double ceiling;
    private AmortizationQuotaStatus status;

    public AmortizationQuota(
            String code,
            String label,
            int valueDate,
            int expiresAt,
            String category,
            String invoiceRef,
            String notes,
            int endsAt,
            int graceDays,
            double discount,
            double ceiling,
            AmortizationQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.expiresAt = expiresAt;
        this.category = category;
        this.invoiceRef = invoiceRef;
        this.notes = notes;
        this.endsAt = endsAt;
        this.graceDays = graceDays;
        this.discount = discount;
        this.ceiling = ceiling;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCategory() {
        return category;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getNotes() {
        return notes;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getDiscount() {
        return discount;
    }

    public double getCeiling() {
        return ceiling;
    }

    public AmortizationQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationQuotaStatus status) {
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

    public boolean canMoveTo(AmortizationQuotaStatus next) {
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
                return next == AmortizationQuotaStatus.REJECTED;
            }
            case REJECTED -> {
                return next == AmortizationQuotaStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AmortizationQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveExposure() {
        return Math.round(ceiling * discount * 100.0) / 100.0;
    }

    public AmortizationQuota copy() {
        return new AmortizationQuota(
                code,
                label,
                valueDate,
                expiresAt,
                category,
                invoiceRef,
                notes,
                endsAt,
                graceDays,
                discount,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
