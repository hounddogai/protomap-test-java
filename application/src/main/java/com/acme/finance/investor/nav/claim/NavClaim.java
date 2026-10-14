package com.acme.finance.investor.nav.claim;

import com.acme.finance.kit.text.Text;

/** The record of a nav claim and its current status. */
public final class NavClaim {
    private final String code;
    private final String name;
    private final String country;
    private final String locale;
    private final int durationMinutes;
    private NavClaimStatus status;

    public NavClaim(
            String code,
            String name,
            String country,
            String locale,
            int durationMinutes,
            NavClaimStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.locale = locale;
        this.durationMinutes = durationMinutes;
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

    public String getLocale() {
        return locale;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public NavClaimStatus getStatus() {
        return status;
    }

    public void setStatus(NavClaimStatus status) {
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

    public boolean canMoveTo(NavClaimStatus next) {
        switch (status) {
            case CREATED -> {
                return next == NavClaimStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NavClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public NavClaim copy() {
        return new NavClaim(code, name, country, locale, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
