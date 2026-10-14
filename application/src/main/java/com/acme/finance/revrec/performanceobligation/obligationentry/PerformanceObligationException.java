package com.acme.finance.revrec.performanceobligation.obligationentry;

import com.acme.finance.kit.text.Text;

/** The record of a performance obligation exception and its current status. */
public final class PerformanceObligationException {
    private String code;
    private final String label;
    private final double floorValue;
    private final String currency;
    private final int retries;
    private final String locale;
    private final String source;
    private int valueDate;
    private int expiresAt;
    private final String checksum;
    private PerformanceObligationExceptionStatus status;

    public PerformanceObligationException(
            String code,
            String label,
            double floorValue,
            String currency,
            int retries,
            String locale,
            String source,
            int valueDate,
            int expiresAt,
            String checksum,
            PerformanceObligationExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.floorValue = floorValue;
        this.currency = currency;
        this.retries = retries;
        this.locale = locale;
        this.source = source;
        this.valueDate = valueDate;
        this.expiresAt = expiresAt;
        this.checksum = checksum;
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

    public double getFloorValue() {
        return floorValue;
    }

    public String getCurrency() {
        return currency;
    }

    public int getRetries() {
        return retries;
    }

    public String getLocale() {
        return locale;
    }

    public String getSource() {
        return source;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public PerformanceObligationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationExceptionStatus status) {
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

    public boolean canMoveTo(PerformanceObligationExceptionStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PerformanceObligationExceptionStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedLoad() {
        return Math.round(floorValue * (double) retries * 100.0) / 100.0;
    }

    public PerformanceObligationException copy() {
        return new PerformanceObligationException(
                code,
                label,
                floorValue,
                currency,
                retries,
                locale,
                source,
                valueDate,
                expiresAt,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
