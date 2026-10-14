package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.text.Text;

/** One fallback vendor spend segment, with what the planners need to act on it. */
public final class FallbackVendorSpendSegment {
    private String code;
    private String label;
    private final String country;
    private final double exposure;
    private String currency;
    private double fxRate;
    private FallbackVendorSpendSegmentStatus status;

    public FallbackVendorSpendSegment(
            String code,
            String label,
            String country,
            double exposure,
            String currency,
            double fxRate,
            FallbackVendorSpendSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.exposure = exposure;
        this.currency = currency;
        this.fxRate = fxRate;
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

    public String getCountry() {
        return country;
    }

    public double getExposure() {
        return exposure;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public FallbackVendorSpendSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackVendorSpendSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FallbackVendorSpendSegmentStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == FallbackVendorSpendSegmentStatus.STOPPED;
            }
            case READY -> {
                return next == FallbackVendorSpendSegmentStatus.DRAINING || next == FallbackVendorSpendSegmentStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackVendorSpendSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback vendor spend segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedValue() {
        return Math.round((exposure - fxRate) * 100.0) / 100.0;
    }

    public FallbackVendorSpendSegment copy() {
        return new FallbackVendorSpendSegment(code, label, country, exposure, currency, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
