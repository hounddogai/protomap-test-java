package com.acme.finance.taxops.taxlot.schedule;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One tax lot schedule, with what the planners need to act on it. */
public final class TaxLotSchedule {
    private final String code;
    private final String label;
    private final double rate;
    private final String country;
    private final Map<String, String> attributes;
    private final boolean active;
    private final int limit;
    private final double discount;
    private String locale;
    private TaxLotScheduleStatus status;

    public TaxLotSchedule(
            String code,
            String label,
            double rate,
            String country,
            Map<String, String> attributes,
            boolean active,
            int limit,
            double discount,
            String locale,
            TaxLotScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.country = country;
        this.attributes = attributes;
        this.active = active;
        this.limit = limit;
        this.discount = discount;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public String getCountry() {
        return country;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isActive() {
        return active;
    }

    public int getLimit() {
        return limit;
    }

    public double getDiscount() {
        return discount;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public TaxLotScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotScheduleStatus status) {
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

    public boolean canMoveTo(TaxLotScheduleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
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

    public void moveTo(TaxLotScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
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

    public double effectiveExposure() {
        return Math.round(((double) limit + rate) * 100.0) / 100.0;
    }

    public TaxLotSchedule copy() {
        return new TaxLotSchedule(code, label, rate, country, attributes, active, limit, discount, locale, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
