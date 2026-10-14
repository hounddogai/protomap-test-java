package com.acme.finance.revrec.performanceobligation.preference;

import com.acme.finance.kit.text.Text;

/** A performance obligation preference. Its code is unique within a tenant. */
public final class PerformanceObligationPreference {
    private final String code;
    private final String title;
    private int updatedAt;
    private final int windowDays;
    private final int attempts;
    private final double rate;
    private final String category;
    private final String entityCode;
    private final double taxRate;
    private PerformanceObligationPreferenceStatus status;

    public PerformanceObligationPreference(
            String code,
            String title,
            int updatedAt,
            int windowDays,
            int attempts,
            double rate,
            String category,
            String entityCode,
            double taxRate,
            PerformanceObligationPreferenceStatus status) {
        this.code = code;
        this.title = title;
        this.updatedAt = updatedAt;
        this.windowDays = windowDays;
        this.attempts = attempts;
        this.rate = rate;
        this.category = category;
        this.entityCode = entityCode;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getRate() {
        return rate;
    }

    public String getCategory() {
        return category;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public PerformanceObligationPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(PerformanceObligationPreferenceStatus status) {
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

    public boolean canMoveTo(PerformanceObligationPreferenceStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PerformanceObligationPreferenceStatus.PENDING || next == PerformanceObligationPreferenceStatus.ACTIVE;
            }
            case PENDING -> {
                return next == PerformanceObligationPreferenceStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == PerformanceObligationPreferenceStatus.SUSPENDED;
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

    public void moveTo(PerformanceObligationPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("performance obligation preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "performance obligation preference", code);
    }

    public double projectedLoad() {
        return Math.round((double) windowDays * taxRate * 100.0) / 100.0;
    }

    public PerformanceObligationPreference copy() {
        return new PerformanceObligationPreference(
                code,
                title,
                updatedAt,
                windowDays,
                attempts,
                rate,
                category,
                entityCode,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
