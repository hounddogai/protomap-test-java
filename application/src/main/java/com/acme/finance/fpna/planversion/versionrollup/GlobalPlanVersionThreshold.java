package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.text.Text;

/** A global plan version threshold. Its code is unique within a tenant. */
public final class GlobalPlanVersionThreshold {
    private final String code;
    private final String title;
    private int createdAt;
    private int attempts;
    private double amount;
    private String timezone;
    private final int capacity;
    private final double minimum;
    private GlobalPlanVersionThresholdStatus status;

    public GlobalPlanVersionThreshold(
            String code,
            String title,
            int createdAt,
            int attempts,
            double amount,
            String timezone,
            int capacity,
            double minimum,
            GlobalPlanVersionThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.attempts = attempts;
        this.amount = amount;
        this.timezone = timezone;
        this.capacity = capacity;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getMinimum() {
        return minimum;
    }

    public GlobalPlanVersionThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalPlanVersionThresholdStatus status) {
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

    public boolean canMoveTo(GlobalPlanVersionThresholdStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == GlobalPlanVersionThresholdStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == GlobalPlanVersionThresholdStatus.REOPENED || next == GlobalPlanVersionThresholdStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == GlobalPlanVersionThresholdStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(GlobalPlanVersionThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global plan version threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedExposure() {
        return Math.round(((double) capacity - minimum) * 100.0) / 100.0;
    }

    public GlobalPlanVersionThreshold copy() {
        return new GlobalPlanVersionThreshold(
                code,
                title,
                createdAt,
                attempts,
                amount,
                timezone,
                capacity,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
