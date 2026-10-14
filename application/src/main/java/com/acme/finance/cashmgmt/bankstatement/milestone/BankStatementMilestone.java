package com.acme.finance.cashmgmt.bankstatement.milestone;

import com.acme.finance.kit.text.Text;

/** One bank statement milestone, with what the planners need to act on it. */
public final class BankStatementMilestone {
    private final String code;
    private final String title;
    private final double rate;
    private String notes;
    private int updatedAt;
    private String locale;
    private final String timezone;
    private final int tenorDays;
    private BankStatementMilestoneStatus status;

    public BankStatementMilestone(
            String code,
            String title,
            double rate,
            String notes,
            int updatedAt,
            String locale,
            String timezone,
            int tenorDays,
            BankStatementMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.notes = notes;
        this.updatedAt = updatedAt;
        this.locale = locale;
        this.timezone = timezone;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public BankStatementMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementMilestoneStatus status) {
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

    public boolean canMoveTo(BankStatementMilestoneStatus next) {
        switch (status) {
            case CREATED -> {
                return next == BankStatementMilestoneStatus.VALIDATED || next == BankStatementMilestoneStatus.PUBLISHED;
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
                return next == BankStatementMilestoneStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "bank statement milestone", code);
    }

    public double projectedExposure() {
        return Math.round((double) updatedAt * rate * 100.0) / 100.0;
    }

    public BankStatementMilestone copy() {
        return new BankStatementMilestone(code, title, rate, notes, updatedAt, locale, timezone, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
