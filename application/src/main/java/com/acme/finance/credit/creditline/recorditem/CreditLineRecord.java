package com.acme.finance.credit.creditline.recorditem;

import com.acme.finance.kit.text.Text;

/** One credit line record, with what the planners need to act on it. */
public final class CreditLineRecord {
    private final String code;
    private String name;
    private double discount;
    private final double fxRate;
    private final String glAccount;
    private String country;
    private final int bookingDate;
    private final String category;
    private final boolean visible;
    private final String channel;
    private final String title;
    private CreditLineRecordStatus status;

    public CreditLineRecord(
            String code,
            String name,
            double discount,
            double fxRate,
            String glAccount,
            String country,
            int bookingDate,
            String category,
            boolean visible,
            String channel,
            String title,
            CreditLineRecordStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.fxRate = fxRate;
        this.glAccount = glAccount;
        this.country = country;
        this.bookingDate = bookingDate;
        this.category = category;
        this.visible = visible;
        this.channel = channel;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getCategory() {
        return category;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getChannel() {
        return channel;
    }

    public String getTitle() {
        return title;
    }

    public CreditLineRecordStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineRecordStatus status) {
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

    public boolean canMoveTo(CreditLineRecordStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CreditLineRecordStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CreditLineRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveVolume() {
        return Math.round((double) bookingDate * discount * 100.0) / 100.0;
    }

    public CreditLineRecord copy() {
        return new CreditLineRecord(
                code,
                name,
                discount,
                fxRate,
                glAccount,
                country,
                bookingDate,
                category,
                visible,
                channel,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
