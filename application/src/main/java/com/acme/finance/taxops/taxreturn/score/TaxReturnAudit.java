package com.acme.finance.taxops.taxreturn.score;

import com.acme.finance.kit.text.Text;

/** A tax return audit. Its code is unique within a tenant. */
public final class TaxReturnAudit {
    private final String code;
    private final String name;
    private final String currency;
    private final String locale;
    private final double discount;
    private final int durationMinutes;
    private final String reviewer;
    private final double interestRate;
    private final String glAccount;
    private final String phone;
    private TaxReturnAuditStatus status;

    public TaxReturnAudit(
            String code,
            String name,
            String currency,
            String locale,
            double discount,
            int durationMinutes,
            String reviewer,
            double interestRate,
            String glAccount,
            String phone,
            TaxReturnAuditStatus status) {
        this.code = code;
        this.name = name;
        this.currency = currency;
        this.locale = locale;
        this.discount = discount;
        this.durationMinutes = durationMinutes;
        this.reviewer = reviewer;
        this.interestRate = interestRate;
        this.glAccount = glAccount;
        this.phone = phone;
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

    public String getLocale() {
        return locale;
    }

    public double getDiscount() {
        return discount;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getPhone() {
        return phone;
    }

    public TaxReturnAuditStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnAuditStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == TaxReturnAuditStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedValue() {
        return Math.round((discount + interestRate) * 100.0) / 100.0;
    }

    public TaxReturnAudit copy() {
        return new TaxReturnAudit(
                code,
                name,
                currency,
                locale,
                discount,
                durationMinutes,
                reviewer,
                interestRate,
                glAccount,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
