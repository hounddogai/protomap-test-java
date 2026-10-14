package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.text.Text;

/** The record of a fallback exposure mapping and its current status. */
public final class FallbackExposureMapping {
    private String code;
    private String name;
    private final int retries;
    private final int tenorDays;
    private double margin;
    private double taxRate;
    private String label;
    private final String currency;
    private FallbackExposureMappingStatus status;

    public FallbackExposureMapping(
            String code,
            String name,
            int retries,
            int tenorDays,
            double margin,
            double taxRate,
            String label,
            String currency,
            FallbackExposureMappingStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.tenorDays = tenorDays;
        this.margin = margin;
        this.taxRate = taxRate;
        this.label = label;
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

    public int getRetries() {
        return retries;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCurrency() {
        return currency;
    }

    public FallbackExposureMappingStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackExposureMappingStatus status) {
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

    public boolean canMoveTo(FallbackExposureMappingStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == FallbackExposureMappingStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == FallbackExposureMappingStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackExposureMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback exposure mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double netVolume() {
        return Math.round((margin + taxRate) * 100.0) / 100.0;
    }

    public FallbackExposureMapping copy() {
        return new FallbackExposureMapping(code, name, retries, tenorDays, margin, taxRate, label, currency, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
