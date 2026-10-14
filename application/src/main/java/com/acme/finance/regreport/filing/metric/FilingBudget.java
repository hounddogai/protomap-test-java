package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.text.Text;

/** A filing budget. Its code is unique within a tenant. */
public final class FilingBudget {
    private String code;
    private String title;
    private double threshold;
    private String timezone;
    private final double discount;
    private FilingBudgetStatus status;

    public FilingBudget(
            String code,
            String title,
            double threshold,
            String timezone,
            double discount,
            FilingBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.timezone = timezone;
        this.discount = discount;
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

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getDiscount() {
        return discount;
    }

    public FilingBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(FilingBudgetStatus status) {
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

    public boolean canMoveTo(FilingBudgetStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == FilingBudgetStatus.CLOSED;
            }
            case PENDING -> {
                return next == FilingBudgetStatus.ACTIVE || next == FilingBudgetStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == FilingBudgetStatus.SUSPENDED || next == FilingBudgetStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == FilingBudgetStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(FilingBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "filing budget", code);
    }

    public double projectedValue() {
        return Math.round((discount + threshold) * 100.0) / 100.0;
    }

    public FilingBudget copy() {
        return new FilingBudget(code, title, threshold, timezone, discount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
