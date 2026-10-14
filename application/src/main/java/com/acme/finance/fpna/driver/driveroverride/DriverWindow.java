package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.text.Text;

/** A driver window. Its code is unique within a tenant. */
public final class DriverWindow {
    private final String code;
    private final String label;
    private final double budget;
    private final double rate;
    private int version;
    private final String unit;
    private final int revision;
    private final String locale;
    private DriverWindowStatus status;

    public DriverWindow(
            String code,
            String label,
            double budget,
            double rate,
            int version,
            String unit,
            int revision,
            String locale,
            DriverWindowStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.rate = rate;
        this.version = version;
        this.unit = unit;
        this.revision = revision;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getBudget() {
        return budget;
    }

    public double getRate() {
        return rate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getUnit() {
        return unit;
    }

    public int getRevision() {
        return revision;
    }

    public String getLocale() {
        return locale;
    }

    public DriverWindowStatus getStatus() {
        return status;
    }

    public void setStatus(DriverWindowStatus status) {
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

    public boolean canMoveTo(DriverWindowStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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

    public void moveTo(DriverWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "driver window", code);
    }

    public double projectedLoad() {
        return Math.round(rate * (double) version * 100.0) / 100.0;
    }

    public DriverWindow copy() {
        return new DriverWindow(code, label, budget, rate, version, unit, revision, locale, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
