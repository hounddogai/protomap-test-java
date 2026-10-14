package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One weighted amortization reservation, with what the planners need to act on it. */
public final class WeightedAmortizationReservation {
    private final String code;
    private String title;
    private int capacity;
    private final int limit;
    private int updatedAt;
    private final int bookingDate;
    private String country;
    private final Map<String, String> attributes;
    private WeightedAmortizationReservationStatus status;

    public WeightedAmortizationReservation(
            String code,
            String title,
            int capacity,
            int limit,
            int updatedAt,
            int bookingDate,
            String country,
            Map<String, String> attributes,
            WeightedAmortizationReservationStatus status) {
        this.code = code;
        this.title = title;
        this.capacity = capacity;
        this.limit = limit;
        this.updatedAt = updatedAt;
        this.bookingDate = bookingDate;
        this.country = country;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getLimit() {
        return limit;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public WeightedAmortizationReservationStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedAmortizationReservationStatus status) {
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

    public boolean canMoveTo(WeightedAmortizationReservationStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == WeightedAmortizationReservationStatus.DRAINING || next == WeightedAmortizationReservationStatus.STOPPED;
            }
            case DRAINING -> {
                return next == WeightedAmortizationReservationStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(WeightedAmortizationReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted amortization reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "weighted amortization reservation", code);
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

    public double projectedLoad() {
        return Math.round(((double) limit + (double) capacity) * 100.0) / 100.0;
    }

    public WeightedAmortizationReservation copy() {
        return new WeightedAmortizationReservation(
                code,
                title,
                capacity,
                limit,
                updatedAt,
                bookingDate,
                country,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
