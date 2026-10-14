package com.acme.finance.revrec.schedule.batch;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A schedule override. Its code is unique within a tenant. */
public final class ScheduleOverride {
    private String code;
    private final String label;
    private final int windowDays;
    private double rate;
    private final Map<String, String> attributes;
    private final String country;
    private int valueDate;
    private double discount;
    private String currency;
    private final double principal;
    private final String locale;
    private ScheduleOverrideStatus status;

    public ScheduleOverride(
            String code,
            String label,
            int windowDays,
            double rate,
            Map<String, String> attributes,
            String country,
            int valueDate,
            double discount,
            String currency,
            double principal,
            String locale,
            ScheduleOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.rate = rate;
        this.attributes = attributes;
        this.country = country;
        this.valueDate = valueDate;
        this.discount = discount;
        this.currency = currency;
        this.principal = principal;
        this.locale = locale;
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

    public int getWindowDays() {
        return windowDays;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCountry() {
        return country;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getLocale() {
        return locale;
    }

    public ScheduleOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduleOverrideStatus next) {
        switch (status) {
            case NEW -> {
                return next == ScheduleOverrideStatus.DONE;
            }
            case QUEUED -> {
                return next == ScheduleOverrideStatus.FAILED;
            }
            case RUNNING -> {
                return next == ScheduleOverrideStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduleOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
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

    public double effectiveTotal() {
        return Math.round((rate - discount) * 100.0) / 100.0;
    }

    public ScheduleOverride copy() {
        return new ScheduleOverride(
                code,
                label,
                windowDays,
                rate,
                attributes,
                country,
                valueDate,
                discount,
                currency,
                principal,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
