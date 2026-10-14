package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.kit.text.Text;

/** The record of a tiered deferral forecast and its current status. */
public final class TieredDeferralForecast {
    private String code;
    private final String name;
    private String label;
    private final int bookingDate;
    private final int windowDays;
    private String phone;
    private final String ownerId;
    private final String ledgerCode;
    private int expiresAt;
    private final int valueDate;
    private final String checksum;
    private TieredDeferralForecastStatus status;

    public TieredDeferralForecast(
            String code,
            String name,
            String label,
            int bookingDate,
            int windowDays,
            String phone,
            String ownerId,
            String ledgerCode,
            int expiresAt,
            int valueDate,
            String checksum,
            TieredDeferralForecastStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.bookingDate = bookingDate;
        this.windowDays = windowDays;
        this.phone = phone;
        this.ownerId = ownerId;
        this.ledgerCode = ledgerCode;
        this.expiresAt = expiresAt;
        this.valueDate = valueDate;
        this.checksum = checksum;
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

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getChecksum() {
        return checksum;
    }

    public TieredDeferralForecastStatus getStatus() {
        return status;
    }

    public void setStatus(TieredDeferralForecastStatus status) {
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

    public boolean canMoveTo(TieredDeferralForecastStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == TieredDeferralForecastStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredDeferralForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered deferral forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedValue() {
        return Math.round(((double) valueDate + (double) windowDays) * 100.0) / 100.0;
    }

    public TieredDeferralForecast copy() {
        return new TieredDeferralForecast(
                code,
                name,
                label,
                bookingDate,
                windowDays,
                phone,
                ownerId,
                ledgerCode,
                expiresAt,
                valueDate,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
