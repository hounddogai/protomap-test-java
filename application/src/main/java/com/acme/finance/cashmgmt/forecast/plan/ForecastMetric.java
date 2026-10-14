package com.acme.finance.cashmgmt.forecast.plan;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A forecast metric as the forecast team keeps it. */
public final class ForecastMetric {
    private final String code;
    private final String name;
    private final double ratio;
    private final String counterparty;
    private final Map<String, String> attributes;
    private final double rate;
    private final String externalRef;
    private final int bookingDate;
    private final double cost;
    private final String segment;
    private final double interestRate;
    private ForecastMetricStatus status;

    public ForecastMetric(
            String code,
            String name,
            double ratio,
            String counterparty,
            Map<String, String> attributes,
            double rate,
            String externalRef,
            int bookingDate,
            double cost,
            String segment,
            double interestRate,
            ForecastMetricStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.counterparty = counterparty;
        this.attributes = attributes;
        this.rate = rate;
        this.externalRef = externalRef;
        this.bookingDate = bookingDate;
        this.cost = cost;
        this.segment = segment;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRatio() {
        return ratio;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getRate() {
        return rate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getCost() {
        return cost;
    }

    public String getSegment() {
        return segment;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public ForecastMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastMetricStatus status) {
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

    public boolean canMoveTo(ForecastMetricStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ForecastMetricStatus.PENDING || next == ForecastMetricStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == ForecastMetricStatus.SUSPENDED;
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

    public void moveTo(ForecastMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast metric %s cannot move from %s to %s", code, status, next));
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

    public double projectedVolume() {
        return Math.round(cost * rate * 100.0) / 100.0;
    }

    public ForecastMetric copy() {
        return new ForecastMetric(
                code,
                name,
                ratio,
                counterparty,
                attributes,
                rate,
                externalRef,
                bookingDate,
                cost,
                segment,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
