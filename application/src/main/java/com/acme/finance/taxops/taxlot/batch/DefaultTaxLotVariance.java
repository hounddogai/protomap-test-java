package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.text.Text;

/** The record of a default tax lot variance and its current status. */
public final class DefaultTaxLotVariance {
    private String code;
    private String label;
    private final int bookingDate;
    private final double approvalLimit;
    private final int windowDays;
    private int expiresAt;
    private String locale;
    private String glAccount;
    private final int sequence;
    private final double rate;
    private final double discount;
    private DefaultTaxLotVarianceStatus status;

    public DefaultTaxLotVariance(
            String code,
            String label,
            int bookingDate,
            double approvalLimit,
            int windowDays,
            int expiresAt,
            String locale,
            String glAccount,
            int sequence,
            double rate,
            double discount,
            DefaultTaxLotVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.bookingDate = bookingDate;
        this.approvalLimit = approvalLimit;
        this.windowDays = windowDays;
        this.expiresAt = expiresAt;
        this.locale = locale;
        this.glAccount = glAccount;
        this.sequence = sequence;
        this.rate = rate;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getSequence() {
        return sequence;
    }

    public double getRate() {
        return rate;
    }

    public double getDiscount() {
        return discount;
    }

    public DefaultTaxLotVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultTaxLotVarianceStatus status) {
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

    public boolean canMoveTo(DefaultTaxLotVarianceStatus next) {
        switch (status) {
            case CREATED -> {
                return next == DefaultTaxLotVarianceStatus.VALIDATED || next == DefaultTaxLotVarianceStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == DefaultTaxLotVarianceStatus.RETIRED;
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

    public void moveTo(DefaultTaxLotVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default tax lot variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedExposure() {
        return Math.round((approvalLimit - rate) * 100.0) / 100.0;
    }

    public DefaultTaxLotVariance copy() {
        return new DefaultTaxLotVariance(
                code,
                label,
                bookingDate,
                approvalLimit,
                windowDays,
                expiresAt,
                locale,
                glAccount,
                sequence,
                rate,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
