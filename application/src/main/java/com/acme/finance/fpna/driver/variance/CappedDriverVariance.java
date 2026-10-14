package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.text.Text;

/** A capped driver variance. Its code is unique within a tenant. */
public final class CappedDriverVariance {
    private String code;
    private final String label;
    private final double threshold;
    private final String locale;
    private String phone;
    private final double fxRate;
    private CappedDriverVarianceStatus status;

    public CappedDriverVariance(
            String code,
            String label,
            double threshold,
            String locale,
            String phone,
            double fxRate,
            CappedDriverVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.locale = locale;
        this.phone = phone;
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

    public double getThreshold() {
        return threshold;
    }

    public String getLocale() {
        return locale;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getFxRate() {
        return fxRate;
    }

    public CappedDriverVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(CappedDriverVarianceStatus status) {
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

    public boolean canMoveTo(CappedDriverVarianceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == CappedDriverVarianceStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == CappedDriverVarianceStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == CappedDriverVarianceStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CappedDriverVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped driver variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped driver variance", code);
    }

    public double adjustedValue() {
        return Math.round(threshold * fxRate * 100.0) / 100.0;
    }

    public CappedDriverVariance copy() {
        return new CappedDriverVariance(code, label, threshold, locale, phone, fxRate, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
