package com.acme.finance.revrec.performanceobligation.segment;

import com.acme.finance.kit.text.Text;

/** One performance obligation budget, with what the planners need to act on it. */
public final class PerformanceObligationBudget {
    private final String code;
    private final String title;
    private final String locale;
    private int expiresAt;
    private final int tenorDays;
    private final int updatedAt;
    private PerformanceObligationBudgetStatus status;

    public PerformanceObligationBudget(
            String code,
            String title,
            String locale,
            int expiresAt,
            int tenorDays,
            int updatedAt,
            PerformanceObligationBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.expiresAt = expiresAt;
        this.tenorDays = tenorDays;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLocale() {
        return locale;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public PerformanceObligationBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationBudgetStatus status) {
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

    public boolean canMoveTo(PerformanceObligationBudgetStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PerformanceObligationBudgetStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PerformanceObligationBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedExposure() {
        return Math.round(((double) expiresAt - (double) updatedAt) * 100.0) / 100.0;
    }

    public PerformanceObligationBudget copy() {
        return new PerformanceObligationBudget(code, title, locale, expiresAt, tenorDays, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
