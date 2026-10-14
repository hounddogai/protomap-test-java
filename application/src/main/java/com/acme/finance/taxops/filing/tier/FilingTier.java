package com.acme.finance.taxops.filing.tier;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A filing tier as the filing team keeps it. */
public final class FilingTier {
    private String code;
    private String name;
    private final double threshold;
    private double rate;
    private double interestRate;
    private final int windowDays;
    private final String currency;
    private final int bookingDate;
    private final int sequence;
    private final Map<String, String> attributes;
    private FilingTierStatus status;

    public FilingTier(
            String code,
            String name,
            double threshold,
            double rate,
            double interestRate,
            int windowDays,
            String currency,
            int bookingDate,
            int sequence,
            Map<String, String> attributes,
            FilingTierStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.rate = rate;
        this.interestRate = interestRate;
        this.windowDays = windowDays;
        this.currency = currency;
        this.bookingDate = bookingDate;
        this.sequence = sequence;
        this.attributes = attributes;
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

    public void setName(String name) {
        this.name = name;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCurrency() {
        return currency;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getSequence() {
        return sequence;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public FilingTierStatus getStatus() {
        return status;
    }

    public void setStatus(FilingTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FilingTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing tier %s cannot move from %s to %s", code, status, next));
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

    public double projectedTotal() {
        return Math.round((threshold - rate) * 100.0) / 100.0;
    }

    public FilingTier copy() {
        return new FilingTier(
                code,
                name,
                threshold,
                rate,
                interestRate,
                windowDays,
                currency,
                bookingDate,
                sequence,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
