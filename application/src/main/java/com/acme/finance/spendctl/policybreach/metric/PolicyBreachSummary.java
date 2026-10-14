package com.acme.finance.spendctl.policybreach.metric;

import com.acme.finance.kit.text.Text;

/** A policy breach summary. Its code is unique within a tenant. */
public final class PolicyBreachSummary {
    private String code;
    private String title;
    private final int windowDays;
    private final double threshold;
    private int durationMinutes;
    private PolicyBreachSummaryStatus status;

    public PolicyBreachSummary(
            String code,
            String title,
            int windowDays,
            double threshold,
            int durationMinutes,
            PolicyBreachSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.windowDays = windowDays;
        this.threshold = threshold;
        this.durationMinutes = durationMinutes;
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

    public int getWindowDays() {
        return windowDays;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public PolicyBreachSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PolicyBreachSummaryStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PolicyBreachSummaryStatus.SUSPENDED || next == PolicyBreachSummaryStatus.CLOSED;
            }
            case PENDING -> {
                return next == PolicyBreachSummaryStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == PolicyBreachSummaryStatus.SUSPENDED || next == PolicyBreachSummaryStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedLoad() {
        return Math.round((threshold + (double) windowDays) * 100.0) / 100.0;
    }

    public PolicyBreachSummary copy() {
        return new PolicyBreachSummary(code, title, windowDays, threshold, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
