package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.kit.text.Text;

/** A scenario estimate as the scenario team keeps it. */
public final class ScenarioEstimate {
    private final String code;
    private final String name;
    private final int capacity;
    private final String country;
    private final String label;
    private final String locale;
    private final double ceiling;
    private final int retries;
    private ScenarioEstimateStatus status;

    public ScenarioEstimate(
            String code,
            String name,
            int capacity,
            String country,
            String label,
            String locale,
            double ceiling,
            int retries,
            ScenarioEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.country = country;
        this.label = label;
        this.locale = locale;
        this.ceiling = ceiling;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getCountry() {
        return country;
    }

    public String getLabel() {
        return label;
    }

    public String getLocale() {
        return locale;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getRetries() {
        return retries;
    }

    public ScenarioEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioEstimateStatus status) {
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

    public boolean canMoveTo(ScenarioEstimateStatus next) {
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
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ScenarioEstimateStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedValue() {
        return Math.round(ceiling * (double) retries * 100.0) / 100.0;
    }

    public ScenarioEstimate copy() {
        return new ScenarioEstimate(code, name, capacity, country, label, locale, ceiling, retries, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
