package com.acme.finance.taxops.filing.forecast;

import com.acme.finance.kit.text.Text;

/** A filing forecast as the filing team keeps it. */
public final class FilingForecast {
    private String code;
    private String label;
    private String country;
    private int attempts;
    private final String externalRef;
    private double floorValue;
    private final boolean archived;
    private final double principal;
    private FilingForecastStatus status;

    public FilingForecast(
            String code,
            String label,
            String country,
            int attempts,
            String externalRef,
            double floorValue,
            boolean archived,
            double principal,
            FilingForecastStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.attempts = attempts;
        this.externalRef = externalRef;
        this.floorValue = floorValue;
        this.archived = archived;
        this.principal = principal;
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

    public void setCountry(String country) {
        this.country = country;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getPrincipal() {
        return principal;
    }

    public FilingForecastStatus getStatus() {
        return status;
    }

    public void setStatus(FilingForecastStatus status) {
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

    public boolean canMoveTo(FilingForecastStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == FilingForecastStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FilingForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round((floorValue - principal) * 100.0) / 100.0;
    }

    public FilingForecast copy() {
        return new FilingForecast(code, label, country, attempts, externalRef, floorValue, archived, principal, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
