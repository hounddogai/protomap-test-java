package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import com.acme.finance.kit.text.Text;

/** One fallback receipt quota, with what the planners need to act on it. */
public final class FallbackReceiptQuota {
    private String code;
    private final String name;
    private String reviewer;
    private String glAccount;
    private final String country;
    private final String locale;
    private final String phone;
    private final int bookingDate;
    private final String fiscalPeriod;
    private final String unit;
    private final String counterparty;
    private FallbackReceiptQuotaStatus status;

    public FallbackReceiptQuota(
            String code,
            String name,
            String reviewer,
            String glAccount,
            String country,
            String locale,
            String phone,
            int bookingDate,
            String fiscalPeriod,
            String unit,
            String counterparty,
            FallbackReceiptQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.glAccount = glAccount;
        this.country = country;
        this.locale = locale;
        this.phone = phone;
        this.bookingDate = bookingDate;
        this.fiscalPeriod = fiscalPeriod;
        this.unit = unit;
        this.counterparty = counterparty;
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

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getCountry() {
        return country;
    }

    public String getLocale() {
        return locale;
    }

    public String getPhone() {
        return phone;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getUnit() {
        return unit;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public FallbackReceiptQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackReceiptQuotaStatus status) {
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

    public boolean canMoveTo(FallbackReceiptQuotaStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == FallbackReceiptQuotaStatus.SUSPENDED || next == FallbackReceiptQuotaStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == FallbackReceiptQuotaStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(FallbackReceiptQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback receipt quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fallback receipt quota", code);
    }

    public double measuredValue() {
        return (double) bookingDate;
    }

    public FallbackReceiptQuota copy() {
        return new FallbackReceiptQuota(
                code,
                name,
                reviewer,
                glAccount,
                country,
                locale,
                phone,
                bookingDate,
                fiscalPeriod,
                unit,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
