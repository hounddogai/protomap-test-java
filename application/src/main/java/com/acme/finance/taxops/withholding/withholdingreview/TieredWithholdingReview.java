package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.text.Text;

/** The record of a tiered withholding review and its current status. */
public final class TieredWithholdingReview {
    private String code;
    private final String name;
    private final String country;
    private final String invoiceRef;
    private double taxRate;
    private TieredWithholdingReviewStatus status;

    public TieredWithholdingReview(
            String code,
            String name,
            String country,
            String invoiceRef,
            double taxRate,
            TieredWithholdingReviewStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.invoiceRef = invoiceRef;
        this.taxRate = taxRate;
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

    public String getCountry() {
        return country;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public TieredWithholdingReviewStatus getStatus() {
        return status;
    }

    public void setStatus(TieredWithholdingReviewStatus status) {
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

    public boolean canMoveTo(TieredWithholdingReviewStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == TieredWithholdingReviewStatus.PUBLISHED || next == TieredWithholdingReviewStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == TieredWithholdingReviewStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TieredWithholdingReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered withholding review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return taxRate;
    }

    public TieredWithholdingReview copy() {
        return new TieredWithholdingReview(code, name, country, invoiceRef, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
