package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.text.Text;

/** One rating cycle, with what the planners need to act on it. */
public final class RatingCycle {
    private final String code;
    private final String name;
    private final double taxRate;
    private final String phone;
    private final String country;
    private final String locale;
    private final double minimum;
    private RatingCycleStatus status;

    public RatingCycle(
            String code,
            String name,
            double taxRate,
            String phone,
            String country,
            String locale,
            double minimum,
            RatingCycleStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.phone = phone;
        this.country = country;
        this.locale = locale;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getPhone() {
        return phone;
    }

    public String getCountry() {
        return country;
    }

    public String getLocale() {
        return locale;
    }

    public double getMinimum() {
        return minimum;
    }

    public RatingCycleStatus getStatus() {
        return status;
    }

    public void setStatus(RatingCycleStatus status) {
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

    public boolean canMoveTo(RatingCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RatingCycleStatus.SUSPENDED || next == RatingCycleStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RatingCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rating cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "rating cycle", code);
    }

    public double adjustedExposure() {
        return Math.round((taxRate - minimum) * 100.0) / 100.0;
    }

    public RatingCycle copy() {
        return new RatingCycle(code, name, taxRate, phone, country, locale, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
