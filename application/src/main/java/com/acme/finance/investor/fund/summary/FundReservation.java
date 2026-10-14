package com.acme.finance.investor.fund.summary;

import com.acme.finance.kit.text.Text;

/** The record of a fund reservation and its current status. */
public final class FundReservation {
    private final String code;
    private final String name;
    private final String currency;
    private final String unit;
    private final double margin;
    private final double threshold;
    private int expiresAt;
    private final String phone;
    private final double ratio;
    private FundReservationStatus status;

    public FundReservation(
            String code,
            String name,
            String currency,
            String unit,
            double margin,
            double threshold,
            int expiresAt,
            String phone,
            double ratio,
            FundReservationStatus status) {
        this.code = code;
        this.name = name;
        this.currency = currency;
        this.unit = unit;
        this.margin = margin;
        this.threshold = threshold;
        this.expiresAt = expiresAt;
        this.phone = phone;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCurrency() {
        return currency;
    }

    public String getUnit() {
        return unit;
    }

    public double getMargin() {
        return margin;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getPhone() {
        return phone;
    }

    public double getRatio() {
        return ratio;
    }

    public FundReservationStatus getStatus() {
        return status;
    }

    public void setStatus(FundReservationStatus status) {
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

    public boolean canMoveTo(FundReservationStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FundReservationStatus.GRANTED || next == FundReservationStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == FundReservationStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FundReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "fund reservation", code);
    }

    public double netVolume() {
        return Math.round(((double) expiresAt + threshold) * 100.0) / 100.0;
    }

    public FundReservation copy() {
        return new FundReservation(code, name, currency, unit, margin, threshold, expiresAt, phone, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
