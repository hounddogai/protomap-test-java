package com.acme.finance.regreport.statutoryreturn.digest;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A regional statutory return target as the statutory return team keeps it. */
public final class RegionalStatutoryReturnTarget {
    private final String code;
    private String label;
    private String country;
    private double ceiling;
    private final Map<String, String> attributes;
    private RegionalStatutoryReturnTargetStatus status;

    public RegionalStatutoryReturnTarget(
            String code,
            String label,
            String country,
            double ceiling,
            Map<String, String> attributes,
            RegionalStatutoryReturnTargetStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.ceiling = ceiling;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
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

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public RegionalStatutoryReturnTargetStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalStatutoryReturnTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalStatutoryReturnTargetStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RegionalStatutoryReturnTargetStatus.SUSPENDED || next == RegionalStatutoryReturnTargetStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalStatutoryReturnTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional statutory return target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double measuredValue() {
        return ceiling;
    }

    public RegionalStatutoryReturnTarget copy() {
        return new RegionalStatutoryReturnTarget(code, label, country, ceiling, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
