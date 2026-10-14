package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.text.Text;

/** The record of a nav exception and its current status. */
public final class NavException {
    private final String code;
    private final String name;
    private final String country;
    private int endsAt;
    private final String reviewer;
    private final double discount;
    private final String counterparty;
    private NavExceptionStatus status;

    public NavException(
            String code,
            String name,
            String country,
            int endsAt,
            String reviewer,
            double discount,
            String counterparty,
            NavExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.endsAt = endsAt;
        this.reviewer = reviewer;
        this.discount = discount;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getDiscount() {
        return discount;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public NavExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(NavExceptionStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(NavExceptionStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == NavExceptionStatus.GRANTED || next == NavExceptionStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == NavExceptionStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(NavExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "nav exception", code);
    }

    public double netVolume() {
        return Math.round((discount + (double) endsAt) * 100.0) / 100.0;
    }

    public NavException copy() {
        return new NavException(code, name, country, endsAt, reviewer, discount, counterparty, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
