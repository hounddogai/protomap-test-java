package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.kit.text.Text;

/** A adaptive validation rollup. Its code is unique within a tenant. */
public final class AdaptiveValidationRollup {
    private final String code;
    private final String label;
    private final String locale;
    private final boolean visible;
    private final int retries;
    private final double rate;
    private final double maximum;
    private final String fiscalPeriod;
    private final String invoiceRef;
    private final double floorValue;
    private AdaptiveValidationRollupStatus status;

    public AdaptiveValidationRollup(
            String code,
            String label,
            String locale,
            boolean visible,
            int retries,
            double rate,
            double maximum,
            String fiscalPeriod,
            String invoiceRef,
            double floorValue,
            AdaptiveValidationRollupStatus status) {
        this.code = code;
        this.label = label;
        this.locale = locale;
        this.visible = visible;
        this.retries = retries;
        this.rate = rate;
        this.maximum = maximum;
        this.fiscalPeriod = fiscalPeriod;
        this.invoiceRef = invoiceRef;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getLocale() {
        return locale;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getRetries() {
        return retries;
    }

    public double getRate() {
        return rate;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public AdaptiveValidationRollupStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveValidationRollupStatus status) {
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

    public boolean canMoveTo(AdaptiveValidationRollupStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == AdaptiveValidationRollupStatus.FAILED;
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

    public void moveTo(AdaptiveValidationRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive validation rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedVolume() {
        return Math.round((double) retries * floorValue * 100.0) / 100.0;
    }

    public AdaptiveValidationRollup copy() {
        return new AdaptiveValidationRollup(
                code,
                label,
                locale,
                visible,
                retries,
                rate,
                maximum,
                fiscalPeriod,
                invoiceRef,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
