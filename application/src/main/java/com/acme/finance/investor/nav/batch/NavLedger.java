package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.text.Text;

/** The record of a nav ledger and its current status. */
public final class NavLedger {
    private final String code;
    private final String name;
    private final String entityCode;
    private final String country;
    private int startsAt;
    private NavLedgerStatus status;

    public NavLedger(
            String code,
            String name,
            String entityCode,
            String country,
            int startsAt,
            NavLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.country = country;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getCountry() {
        return country;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public NavLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(NavLedgerStatus status) {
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

    public boolean canMoveTo(NavLedgerStatus next) {
        switch (status) {
            case CREATED -> {
                return next == NavLedgerStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == NavLedgerStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(NavLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nav ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "nav ledger", code);
    }

    public double measuredValue() {
        return (double) startsAt;
    }

    public NavLedger copy() {
        return new NavLedger(code, name, entityCode, country, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
