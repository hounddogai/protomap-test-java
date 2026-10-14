package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.text.Text;

/** A journal summary. Its code is unique within a tenant. */
public final class JournalSummary {
    private final String code;
    private final String title;
    private final int graceDays;
    private final double fxRate;
    private final String phone;
    private final double principal;
    private final int bookingDate;
    private final int durationMinutes;
    private JournalSummaryStatus status;

    public JournalSummary(
            String code,
            String title,
            int graceDays,
            double fxRate,
            String phone,
            double principal,
            int bookingDate,
            int durationMinutes,
            JournalSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.fxRate = fxRate;
        this.phone = phone;
        this.principal = principal;
        this.bookingDate = bookingDate;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getPhone() {
        return phone;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public JournalSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(JournalSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(JournalSummaryStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == JournalSummaryStatus.RESOLVED || next == JournalSummaryStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == JournalSummaryStatus.REOPENED || next == JournalSummaryStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == JournalSummaryStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(JournalSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("journal summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netLoad() {
        return Math.round((principal + (double) graceDays) * 100.0) / 100.0;
    }

    public JournalSummary copy() {
        return new JournalSummary(
                code,
                title,
                graceDays,
                fxRate,
                phone,
                principal,
                bookingDate,
                durationMinutes,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
