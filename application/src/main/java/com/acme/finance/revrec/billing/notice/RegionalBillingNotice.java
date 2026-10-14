package com.acme.finance.revrec.billing.notice;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A regional billing notice as the billing team keeps it. */
public final class RegionalBillingNotice {
    private final String code;
    private final String name;
    private double floorValue;
    private final String fiscalPeriod;
    private String glAccount;
    private final Map<String, String> attributes;
    private final int graceDays;
    private final double cost;
    private int bookingDate;
    private RegionalBillingNoticeStatus status;

    public RegionalBillingNotice(
            String code,
            String name,
            double floorValue,
            String fiscalPeriod,
            String glAccount,
            Map<String, String> attributes,
            int graceDays,
            double cost,
            int bookingDate,
            RegionalBillingNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.fiscalPeriod = fiscalPeriod;
        this.glAccount = glAccount;
        this.attributes = attributes;
        this.graceDays = graceDays;
        this.cost = cost;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getCost() {
        return cost;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public RegionalBillingNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalBillingNoticeStatus status) {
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

    public boolean canMoveTo(RegionalBillingNoticeStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RegionalBillingNoticeStatus.SUSPENDED || next == RegionalBillingNoticeStatus.CLOSED;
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

    public void moveTo(RegionalBillingNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional billing notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "regional billing notice", code);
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

    public double weightedValue() {
        return Math.round(((double) graceDays + cost) * 100.0) / 100.0;
    }

    public RegionalBillingNotice copy() {
        return new RegionalBillingNotice(
                code,
                name,
                floorValue,
                fiscalPeriod,
                glAccount,
                attributes,
                graceDays,
                cost,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
