package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.text.Text;

/** A seasonal forecast metric. Its code is unique within a tenant. */
public final class SeasonalForecastMetric {
    private String code;
    private String label;
    private final int graceDays;
    private final double taxRate;
    private String externalRef;
    private final String timezone;
    private SeasonalForecastMetricStatus status;

    public SeasonalForecastMetric(
            String code,
            String label,
            int graceDays,
            double taxRate,
            String externalRef,
            String timezone,
            SeasonalForecastMetricStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.taxRate = taxRate;
        this.externalRef = externalRef;
        this.timezone = timezone;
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

    public int getGraceDays() {
        return graceDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getTimezone() {
        return timezone;
    }

    public SeasonalForecastMetricStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalForecastMetricStatus status) {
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

    public boolean canMoveTo(SeasonalForecastMetricStatus next) {
        switch (status) {
            case NEW -> {
                return next == SeasonalForecastMetricStatus.QUEUED;
            }
            case QUEUED -> {
                return next == SeasonalForecastMetricStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SeasonalForecastMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal forecast metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "seasonal forecast metric", code);
    }

    public double effectiveTotal() {
        return Math.round((taxRate - (double) graceDays) * 100.0) / 100.0;
    }

    public SeasonalForecastMetric copy() {
        return new SeasonalForecastMetric(code, label, graceDays, taxRate, externalRef, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
