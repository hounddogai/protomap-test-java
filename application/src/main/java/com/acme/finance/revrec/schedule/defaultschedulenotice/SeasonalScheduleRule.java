package com.acme.finance.revrec.schedule.defaultschedulenotice;

import com.acme.finance.kit.text.Text;

/** A seasonal schedule rule. Its code is unique within a tenant. */
public final class SeasonalScheduleRule {
    private final String code;
    private final String name;
    private final int bookingDate;
    private final double exposure;
    private final boolean pinned;
    private SeasonalScheduleRuleStatus status;

    public SeasonalScheduleRule(
            String code,
            String name,
            int bookingDate,
            double exposure,
            boolean pinned,
            SeasonalScheduleRuleStatus status) {
        this.code = code;
        this.name = name;
        this.bookingDate = bookingDate;
        this.exposure = exposure;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isPinned() {
        return pinned;
    }

    public SeasonalScheduleRuleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalScheduleRuleStatus status) {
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

    public boolean canMoveTo(SeasonalScheduleRuleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == SeasonalScheduleRuleStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == SeasonalScheduleRuleStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalScheduleRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal schedule rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedTotal() {
        return Math.round(((double) bookingDate + exposure) * 100.0) / 100.0;
    }

    public SeasonalScheduleRule copy() {
        return new SeasonalScheduleRule(code, name, bookingDate, exposure, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
