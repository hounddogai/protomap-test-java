package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.text.Text;

/** The record of a bank statement draft and its current status. */
public final class BankStatementDraft {
    private final String code;
    private String title;
    private String locale;
    private String region;
    private final int bookingDate;
    private BankStatementDraftStatus status;

    public BankStatementDraft(
            String code,
            String title,
            String locale,
            String region,
            int bookingDate,
            BankStatementDraftStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.region = region;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public BankStatementDraftStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BankStatementDraftStatus next) {
        switch (status) {
            case IDLE -> {
                return next == BankStatementDraftStatus.DRAINING;
            }
            case WARMING -> {
                return next == BankStatementDraftStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == BankStatementDraftStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return (double) bookingDate;
    }

    public BankStatementDraft copy() {
        return new BankStatementDraft(code, title, locale, region, bookingDate, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
