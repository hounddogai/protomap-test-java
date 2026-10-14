package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.text.Text;

/** One scheduled purchase card summary, with what the planners need to act on it. */
public final class ScheduledPurchaseCardSummary {
    private String code;
    private String title;
    private int startsAt;
    private int limit;
    private final int windowDays;
    private ScheduledPurchaseCardSummaryStatus status;

    public ScheduledPurchaseCardSummary(
            String code,
            String title,
            int startsAt,
            int limit,
            int windowDays,
            ScheduledPurchaseCardSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.limit = limit;
        this.windowDays = windowDays;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public ScheduledPurchaseCardSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledPurchaseCardSummaryStatus status) {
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

    public boolean canMoveTo(ScheduledPurchaseCardSummaryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ScheduledPurchaseCardSummaryStatus.DONE;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == ScheduledPurchaseCardSummaryStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledPurchaseCardSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled purchase card summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedTotal() {
        return Math.round((double) startsAt * (double) limit * 100.0) / 100.0;
    }

    public ScheduledPurchaseCardSummary copy() {
        return new ScheduledPurchaseCardSummary(code, title, startsAt, limit, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
