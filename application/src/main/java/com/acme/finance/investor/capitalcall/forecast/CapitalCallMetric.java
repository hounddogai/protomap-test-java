package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.text.Text;

/** A capital call metric. Its code is unique within a tenant. */
public final class CapitalCallMetric {
    private final String code;
    private final String label;
    private final String currency;
    private final String counterparty;
    private final String country;
    private final boolean active;
    private final double minimum;
    private int version;
    private final String entityCode;
    private final double fxRate;
    private final double maximum;
    private CapitalCallMetricStatus status;

    public CapitalCallMetric(
            String code,
            String label,
            String currency,
            String counterparty,
            String country,
            boolean active,
            double minimum,
            int version,
            String entityCode,
            double fxRate,
            double maximum,
            CapitalCallMetricStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.counterparty = counterparty;
        this.country = country;
        this.active = active;
        this.minimum = minimum;
        this.version = version;
        this.entityCode = entityCode;
        this.fxRate = fxRate;
        this.maximum = maximum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCurrency() {
        return currency;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCountry() {
        return country;
    }

    public boolean isActive() {
        return active;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getMaximum() {
        return maximum;
    }

    public CapitalCallMetricStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallMetricStatus status) {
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

    public boolean canMoveTo(CapitalCallMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == CapitalCallMetricStatus.REVOKED;
            }
            case REVOKED -> {
                return next == CapitalCallMetricStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netExposure() {
        return Math.round(((double) version - minimum) * 100.0) / 100.0;
    }

    public CapitalCallMetric copy() {
        return new CapitalCallMetric(
                code,
                label,
                currency,
                counterparty,
                country,
                active,
                minimum,
                version,
                entityCode,
                fxRate,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
