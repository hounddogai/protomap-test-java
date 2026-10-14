package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One right of use forecast, with what the planners need to act on it. */
public final class RightOfUseForecast {
    private final String code;
    private final String name;
    private final Map<String, String> attributes;
    private final int limit;
    private final double interestRate;
    private final String timezone;
    private final int quantity;
    private final double rate;
    private final int bookingDate;
    private RightOfUseForecastStatus status;

    public RightOfUseForecast(
            String code,
            String name,
            Map<String, String> attributes,
            int limit,
            double interestRate,
            String timezone,
            int quantity,
            double rate,
            int bookingDate,
            RightOfUseForecastStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.limit = limit;
        this.interestRate = interestRate;
        this.timezone = timezone;
        this.quantity = quantity;
        this.rate = rate;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getLimit() {
        return limit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getRate() {
        return rate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public RightOfUseForecastStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseForecastStatus status) {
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

    public boolean canMoveTo(RightOfUseForecastStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == RightOfUseForecastStatus.IN_PROGRESS || next == RightOfUseForecastStatus.CANCELLED;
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
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use forecast %s cannot move from %s to %s", code, status, next));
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
        return Math.round(((double) limit - rate) * 100.0) / 100.0;
    }

    public RightOfUseForecast copy() {
        return new RightOfUseForecast(
                code,
                name,
                attributes,
                limit,
                interestRate,
                timezone,
                quantity,
                rate,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
