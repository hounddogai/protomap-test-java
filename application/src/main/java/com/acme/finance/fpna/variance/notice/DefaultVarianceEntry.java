package com.acme.finance.fpna.variance.notice;

import com.acme.finance.kit.text.Text;

/** The record of a default variance entry and its current status. */
public final class DefaultVarianceEntry {
    private String code;
    private String title;
    private double floorValue;
    private final int retries;
    private String phone;
    private final int tenorDays;
    private final String locale;
    private final String glAccount;
    private final double rate;
    private final double budget;
    private final String contactEmail;
    private DefaultVarianceEntryStatus status;

    public DefaultVarianceEntry(
            String code,
            String title,
            double floorValue,
            int retries,
            String phone,
            int tenorDays,
            String locale,
            String glAccount,
            double rate,
            double budget,
            String contactEmail,
            DefaultVarianceEntryStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.retries = retries;
        this.phone = phone;
        this.tenorDays = tenorDays;
        this.locale = locale;
        this.glAccount = glAccount;
        this.rate = rate;
        this.budget = budget;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public int getRetries() {
        return retries;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getLocale() {
        return locale;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getRate() {
        return rate;
    }

    public double getBudget() {
        return budget;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public DefaultVarianceEntryStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultVarianceEntryStatus status) {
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

    public boolean canMoveTo(DefaultVarianceEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == DefaultVarianceEntryStatus.GRANTED || next == DefaultVarianceEntryStatus.REVOKED;
            }
            case GRANTED -> {
                return next == DefaultVarianceEntryStatus.REVOKED || next == DefaultVarianceEntryStatus.EXPIRED;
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

    public void moveTo(DefaultVarianceEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default variance entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedLoad() {
        return Math.round((double) tenorDays * (double) retries * 100.0) / 100.0;
    }

    public DefaultVarianceEntry copy() {
        return new DefaultVarianceEntry(
                code,
                title,
                floorValue,
                retries,
                phone,
                tenorDays,
                locale,
                glAccount,
                rate,
                budget,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
