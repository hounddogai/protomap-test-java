package com.acme.finance.investor.capitalcall.request;

import com.acme.finance.kit.text.Text;

/** A global capital call reservation. Its code is unique within a tenant. */
public final class GlobalCapitalCallReservation {
    private final String code;
    private String title;
    private double cost;
    private final int priority;
    private String locale;
    private final boolean approved;
    private GlobalCapitalCallReservationStatus status;

    public GlobalCapitalCallReservation(
            String code,
            String title,
            double cost,
            int priority,
            String locale,
            boolean approved,
            GlobalCapitalCallReservationStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.priority = priority;
        this.locale = locale;
        this.approved = approved;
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

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getPriority() {
        return priority;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public boolean isApproved() {
        return approved;
    }

    public GlobalCapitalCallReservationStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalCapitalCallReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalCapitalCallReservationStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == GlobalCapitalCallReservationStatus.PUBLISHED || next == GlobalCapitalCallReservationStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == GlobalCapitalCallReservationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(GlobalCapitalCallReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global capital call reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global capital call reservation", code);
    }

    public double weightedValue() {
        return Math.round((cost + (double) priority) * 100.0) / 100.0;
    }

    public GlobalCapitalCallReservation copy() {
        return new GlobalCapitalCallReservation(code, title, cost, priority, locale, approved, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
