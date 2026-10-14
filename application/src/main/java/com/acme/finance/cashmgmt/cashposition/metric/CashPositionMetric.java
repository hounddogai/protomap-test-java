package com.acme.finance.cashmgmt.cashposition.metric;

import com.acme.finance.kit.text.Text;

/** The record of a cash position metric and its current status. */
public final class CashPositionMetric {
    private String code;
    private final String name;
    private final String title;
    private final String country;
    private final double discount;
    private final int bookingDate;
    private CashPositionMetricStatus status;

    public CashPositionMetric(
            String code,
            String name,
            String title,
            String country,
            double discount,
            int bookingDate,
            CashPositionMetricStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.country = country;
        this.discount = discount;
        this.bookingDate = bookingDate;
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

    public String getTitle() {
        return title;
    }

    public String getCountry() {
        return country;
    }

    public double getDiscount() {
        return discount;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public CashPositionMetricStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionMetricStatus status) {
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

    public boolean canMoveTo(CashPositionMetricStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CashPositionMetricStatus.READY;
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
                return next == CashPositionMetricStatus.DRAINING;
            }
            case DRAINING -> {
                return next == CashPositionMetricStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedExposure() {
        return Math.round(((double) bookingDate - discount) * 100.0) / 100.0;
    }

    public CashPositionMetric copy() {
        return new CashPositionMetric(code, name, title, country, discount, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
