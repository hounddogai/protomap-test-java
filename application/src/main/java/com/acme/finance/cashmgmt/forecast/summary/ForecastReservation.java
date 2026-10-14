package com.acme.finance.cashmgmt.forecast.summary;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A forecast reservation as the forecast team keeps it. */
public final class ForecastReservation {
    private final String code;
    private final String name;
    private final String locale;
    private final Map<String, String> attributes;
    private final boolean approved;
    private final double score;
    private ForecastReservationStatus status;

    public ForecastReservation(
            String code,
            String name,
            String locale,
            Map<String, String> attributes,
            boolean approved,
            double score,
            ForecastReservationStatus status) {
        this.code = code;
        this.name = name;
        this.locale = locale;
        this.attributes = attributes;
        this.approved = approved;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLocale() {
        return locale;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getScore() {
        return score;
    }

    public ForecastReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastReservationStatus status) {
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

    public boolean canMoveTo(ForecastReservationStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ForecastReservationStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ForecastReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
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
        return score;
    }

    public ForecastReservation copy() {
        return new ForecastReservation(code, name, locale, attributes, approved, score, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
