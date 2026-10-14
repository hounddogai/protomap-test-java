package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.text.Text;

/** A weighted accrual audit. Its code is unique within a tenant. */
public final class WeightedAccrualAudit {
    private String code;
    private String label;
    private final double budget;
    private int windowDays;
    private int bookingDate;
    private final String locale;
    private WeightedAccrualAuditStatus status;

    public WeightedAccrualAudit(
            String code,
            String label,
            double budget,
            int windowDays,
            int bookingDate,
            String locale,
            WeightedAccrualAuditStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.windowDays = windowDays;
        this.bookingDate = bookingDate;
        this.locale = locale;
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

    public double getBudget() {
        return budget;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getLocale() {
        return locale;
    }

    public WeightedAccrualAuditStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedAccrualAuditStatus status) {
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

    public boolean canMoveTo(WeightedAccrualAuditStatus next) {
        switch (status) {
            case CREATED -> {
                return next == WeightedAccrualAuditStatus.PUBLISHED || next == WeightedAccrualAuditStatus.RETIRED;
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

    public void moveTo(WeightedAccrualAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted accrual audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netTotal() {
        return Math.round((double) windowDays * (double) bookingDate * 100.0) / 100.0;
    }

    public WeightedAccrualAudit copy() {
        return new WeightedAccrualAudit(code, label, budget, windowDays, bookingDate, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
