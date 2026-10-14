package com.acme.finance.revrec.performanceobligation.budget;

import com.acme.finance.kit.text.Text;

/** One default performance obligation exception, with what the planners need to act on it. */
public final class DefaultPerformanceObligationException {
    private String code;
    private String title;
    private double amount;
    private String category;
    private final int priority;
    private DefaultPerformanceObligationExceptionStatus status;

    public DefaultPerformanceObligationException(
            String code,
            String title,
            double amount,
            String category,
            int priority,
            DefaultPerformanceObligationExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.priority = priority;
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getPriority() {
        return priority;
    }

    public DefaultPerformanceObligationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultPerformanceObligationExceptionStatus status) {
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

    public boolean canMoveTo(DefaultPerformanceObligationExceptionStatus next) {
        switch (status) {
            case NEW -> {
                return next == DefaultPerformanceObligationExceptionStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == DefaultPerformanceObligationExceptionStatus.DONE || next == DefaultPerformanceObligationExceptionStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultPerformanceObligationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default performance obligation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedVolume() {
        return Math.round(((double) priority + amount) * 100.0) / 100.0;
    }

    public DefaultPerformanceObligationException copy() {
        return new DefaultPerformanceObligationException(code, title, amount, category, priority, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
