package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.text.Text;

/** One scenario override, with what the planners need to act on it. */
public final class ScenarioOverride {
    private final String code;
    private final String label;
    private final String currency;
    private final double taxRate;
    private final String region;
    private final boolean archived;
    private final double maximum;
    private ScenarioOverrideStatus status;

    public ScenarioOverride(
            String code,
            String label,
            String currency,
            double taxRate,
            String region,
            boolean archived,
            double maximum,
            ScenarioOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.taxRate = taxRate;
        this.region = region;
        this.archived = archived;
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

    public double getTaxRate() {
        return taxRate;
    }

    public String getRegion() {
        return region;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getMaximum() {
        return maximum;
    }

    public ScenarioOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioOverrideStatus status) {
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

    public boolean canMoveTo(ScenarioOverrideStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == ScenarioOverrideStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == ScenarioOverrideStatus.COMPLETED || next == ScenarioOverrideStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ScenarioOverrideStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scenario override", code);
    }

    public double netValue() {
        return Math.round((maximum - taxRate) * 100.0) / 100.0;
    }

    public ScenarioOverride copy() {
        return new ScenarioOverride(code, label, currency, taxRate, region, archived, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
