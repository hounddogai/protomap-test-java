package com.acme.finance.cashmgmt.forecast.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a forecast digest and its current status. */
public final class ForecastDigest {
    private String code;
    private final String label;
    private final double rate;
    private String phone;
    private String locale;
    private double taxRate;
    private int tenorDays;
    private final double exposure;
    private ForecastDigestStatus status;

    public ForecastDigest(
            String code,
            String label,
            double rate,
            String phone,
            String locale,
            double taxRate,
            int tenorDays,
            double exposure,
            ForecastDigestStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.phone = phone;
        this.locale = locale;
        this.taxRate = taxRate;
        this.tenorDays = tenorDays;
        this.exposure = exposure;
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

    public double getRate() {
        return rate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getExposure() {
        return exposure;
    }

    public ForecastDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ForecastDigestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ForecastDigestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ForecastDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedValue() {
        return Math.round((rate - (double) tenorDays) * 100.0) / 100.0;
    }

    public ForecastDigest copy() {
        return new ForecastDigest(code, label, rate, phone, locale, taxRate, tenorDays, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
