package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.text.Text;

/** One scheduled reconciliation group, with what the planners need to act on it. */
public final class ScheduledReconciliationGroup {
    private String code;
    private final String title;
    private final int attempts;
    private final double ratio;
    private int windowDays;
    private String locale;
    private final double cost;
    private final int bookingDate;
    private final int tenorDays;
    private final int graceDays;
    private final String currency;
    private ScheduledReconciliationGroupStatus status;

    public ScheduledReconciliationGroup(
            String code,
            String title,
            int attempts,
            double ratio,
            int windowDays,
            String locale,
            double cost,
            int bookingDate,
            int tenorDays,
            int graceDays,
            String currency,
            ScheduledReconciliationGroupStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.ratio = ratio;
        this.windowDays = windowDays;
        this.locale = locale;
        this.cost = cost;
        this.bookingDate = bookingDate;
        this.tenorDays = tenorDays;
        this.graceDays = graceDays;
        this.currency = currency;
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

    public int getAttempts() {
        return attempts;
    }

    public double getRatio() {
        return ratio;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getCost() {
        return cost;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getCurrency() {
        return currency;
    }

    public ScheduledReconciliationGroupStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledReconciliationGroupStatus status) {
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

    public boolean canMoveTo(ScheduledReconciliationGroupStatus next) {
        switch (status) {
            case NEW -> {
                return next == ScheduledReconciliationGroupStatus.RUNNING || next == ScheduledReconciliationGroupStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == ScheduledReconciliationGroupStatus.FAILED;
            }
            case DONE -> {
                return next == ScheduledReconciliationGroupStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledReconciliationGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled reconciliation group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedTotal() {
        return Math.round((double) graceDays * (double) windowDays * 100.0) / 100.0;
    }

    public ScheduledReconciliationGroup copy() {
        return new ScheduledReconciliationGroup(
                code,
                title,
                attempts,
                ratio,
                windowDays,
                locale,
                cost,
                bookingDate,
                tenorDays,
                graceDays,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
