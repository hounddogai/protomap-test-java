package com.acme.finance.revrec.performanceobligation.adjustment;

import com.acme.finance.kit.text.Text;

/** One scheduled performance obligation adjustment, with what the planners need to act on it. */
public final class ScheduledPerformanceObligationAdjustment {
    private final String code;
    private String name;
    private final int tenorDays;
    private final double ceiling;
    private String category;
    private final String phone;
    private final String externalRef;
    private int priority;
    private ScheduledPerformanceObligationAdjustmentStatus status;

    public ScheduledPerformanceObligationAdjustment(
            String code,
            String name,
            int tenorDays,
            double ceiling,
            String category,
            String phone,
            String externalRef,
            int priority,
            ScheduledPerformanceObligationAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.ceiling = ceiling;
        this.category = category;
        this.phone = phone;
        this.externalRef = externalRef;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPhone() {
        return phone;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public ScheduledPerformanceObligationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledPerformanceObligationAdjustmentStatus status) {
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

    public boolean canMoveTo(ScheduledPerformanceObligationAdjustmentStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ScheduledPerformanceObligationAdjustmentStatus.ACTIVE || next == ScheduledPerformanceObligationAdjustmentStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == ScheduledPerformanceObligationAdjustmentStatus.SUSPENDED || next == ScheduledPerformanceObligationAdjustmentStatus.CLOSED;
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

    public void moveTo(ScheduledPerformanceObligationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled performance obligation adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scheduled performance obligation adjustment", code);
    }

    public double effectiveExposure() {
        return Math.round((ceiling + (double) tenorDays) * 100.0) / 100.0;
    }

    public ScheduledPerformanceObligationAdjustment copy() {
        return new ScheduledPerformanceObligationAdjustment(
                code,
                name,
                tenorDays,
                ceiling,
                category,
                phone,
                externalRef,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
