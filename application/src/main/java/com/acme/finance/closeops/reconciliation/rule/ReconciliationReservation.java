package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.text.Text;

/** One reconciliation reservation, with what the planners need to act on it. */
public final class ReconciliationReservation {
    private String code;
    private final String name;
    private final String country;
    private String channel;
    private final String label;
    private final double weight;
    private final String unit;
    private final String timezone;
    private final boolean active;
    private final double exposure;
    private ReconciliationReservationStatus status;

    public ReconciliationReservation(
            String code,
            String name,
            String country,
            String channel,
            String label,
            double weight,
            String unit,
            String timezone,
            boolean active,
            double exposure,
            ReconciliationReservationStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.channel = channel;
        this.label = label;
        this.weight = weight;
        this.unit = unit;
        this.timezone = timezone;
        this.active = active;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getLabel() {
        return label;
    }

    public double getWeight() {
        return weight;
    }

    public String getUnit() {
        return unit;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isActive() {
        return active;
    }

    public double getExposure() {
        return exposure;
    }

    public ReconciliationReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationReservationStatus next) {
        switch (status) {
            case OPEN -> {
                return next == ReconciliationReservationStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == ReconciliationReservationStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveValue() {
        return Math.round((exposure + weight) * 100.0) / 100.0;
    }

    public ReconciliationReservation copy() {
        return new ReconciliationReservation(
                code,
                name,
                country,
                channel,
                label,
                weight,
                unit,
                timezone,
                active,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
