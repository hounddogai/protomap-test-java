package com.acme.finance.cashmgmt.forecast.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a forecast notice and its current status. */
public final class ForecastNotice {
    private String code;
    private String label;
    private final double margin;
    private final String description;
    private String contactEmail;
    private final int capacity;
    private final String phone;
    private final int windowDays;
    private final double discount;
    private final String country;
    private final double principal;
    private ForecastNoticeStatus status;

    public ForecastNotice(
            String code,
            String label,
            double margin,
            String description,
            String contactEmail,
            int capacity,
            String phone,
            int windowDays,
            double discount,
            String country,
            double principal,
            ForecastNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.margin = margin;
        this.description = description;
        this.contactEmail = contactEmail;
        this.capacity = capacity;
        this.phone = phone;
        this.windowDays = windowDays;
        this.discount = discount;
        this.country = country;
        this.principal = principal;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMargin() {
        return margin;
    }

    public String getDescription() {
        return description;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getPhone() {
        return phone;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getDiscount() {
        return discount;
    }

    public String getCountry() {
        return country;
    }

    public double getPrincipal() {
        return principal;
    }

    public ForecastNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastNoticeStatus status) {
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

    public boolean canMoveTo(ForecastNoticeStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ForecastNoticeStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ForecastNoticeStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ForecastNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((margin - (double) capacity) * 100.0) / 100.0;
    }

    public ForecastNotice copy() {
        return new ForecastNotice(
                code,
                label,
                margin,
                description,
                contactEmail,
                capacity,
                phone,
                windowDays,
                discount,
                country,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
