package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.text.Text;

/** One scheduled spend limit metric, with what the planners need to act on it. */
public final class ScheduledSpendLimitMetric {
    private final String code;
    private final String title;
    private final double interestRate;
    private final double ceiling;
    private final int graceDays;
    private final int windowDays;
    private ScheduledSpendLimitMetricStatus status;

    public ScheduledSpendLimitMetric(
            String code,
            String title,
            double interestRate,
            double ceiling,
            int graceDays,
            int windowDays,
            ScheduledSpendLimitMetricStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.ceiling = ceiling;
        this.graceDays = graceDays;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public ScheduledSpendLimitMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledSpendLimitMetricStatus status) {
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

    public boolean canMoveTo(ScheduledSpendLimitMetricStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == ScheduledSpendLimitMetricStatus.REVOKED;
            }
            case REVOKED -> {
                return next == ScheduledSpendLimitMetricStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledSpendLimitMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled spend limit metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedExposure() {
        return Math.round((ceiling + (double) windowDays) * 100.0) / 100.0;
    }

    public ScheduledSpendLimitMetric copy() {
        return new ScheduledSpendLimitMetric(code, title, interestRate, ceiling, graceDays, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
