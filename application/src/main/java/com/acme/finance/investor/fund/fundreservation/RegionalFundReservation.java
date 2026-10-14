package com.acme.finance.investor.fund.fundreservation;

import com.acme.finance.kit.text.Text;

/** The record of a regional fund reservation and its current status. */
public final class RegionalFundReservation {
    private final String code;
    private final String name;
    private final int limit;
    private int startsAt;
    private final int tenorDays;
    private final String locale;
    private final int endsAt;
    private final int expiresAt;
    private final double amount;
    private final double fxRate;
    private final String phone;
    private RegionalFundReservationStatus status;

    public RegionalFundReservation(
            String code,
            String name,
            int limit,
            int startsAt,
            int tenorDays,
            String locale,
            int endsAt,
            int expiresAt,
            double amount,
            double fxRate,
            String phone,
            RegionalFundReservationStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.startsAt = startsAt;
        this.tenorDays = tenorDays;
        this.locale = locale;
        this.endsAt = endsAt;
        this.expiresAt = expiresAt;
        this.amount = amount;
        this.fxRate = fxRate;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getLimit() {
        return limit;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getLocale() {
        return locale;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public double getAmount() {
        return amount;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getPhone() {
        return phone;
    }

    public RegionalFundReservationStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalFundReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalFundReservationStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RegionalFundReservationStatus.IN_REVIEW || next == RegionalFundReservationStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == RegionalFundReservationStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == RegionalFundReservationStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RegionalFundReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional fund reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "regional fund reservation", code);
    }

    public double effectiveLoad() {
        return Math.round((amount - (double) expiresAt) * 100.0) / 100.0;
    }

    public RegionalFundReservation copy() {
        return new RegionalFundReservation(
                code,
                name,
                limit,
                startsAt,
                tenorDays,
                locale,
                endsAt,
                expiresAt,
                amount,
                fxRate,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
