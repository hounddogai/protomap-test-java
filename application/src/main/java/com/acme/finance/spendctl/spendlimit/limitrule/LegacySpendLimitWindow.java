package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.text.Text;

/** A legacy spend limit window as the spend limit team keeps it. */
public final class LegacySpendLimitWindow {
    private final String code;
    private String name;
    private final int attempts;
    private double maximum;
    private final String entityCode;
    private final boolean pinned;
    private int updatedAt;
    private String currency;
    private final String costCenter;
    private int expiresAt;
    private LegacySpendLimitWindowStatus status;

    public LegacySpendLimitWindow(
            String code,
            String name,
            int attempts,
            double maximum,
            String entityCode,
            boolean pinned,
            int updatedAt,
            String currency,
            String costCenter,
            int expiresAt,
            LegacySpendLimitWindowStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.maximum = maximum;
        this.entityCode = entityCode;
        this.pinned = pinned;
        this.updatedAt = updatedAt;
        this.currency = currency;
        this.costCenter = costCenter;
        this.expiresAt = expiresAt;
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

    public int getAttempts() {
        return attempts;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public LegacySpendLimitWindowStatus getStatus() {
        return status;
    }

    public void setStatus(LegacySpendLimitWindowStatus status) {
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

    public boolean canMoveTo(LegacySpendLimitWindowStatus next) {
        switch (status) {
            case NEW -> {
                return next == LegacySpendLimitWindowStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LegacySpendLimitWindowStatus.DONE;
            }
            case DONE -> {
                return next == LegacySpendLimitWindowStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LegacySpendLimitWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy spend limit window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "legacy spend limit window", code);
    }

    public double adjustedExposure() {
        return Math.round((maximum + (double) attempts) * 100.0) / 100.0;
    }

    public LegacySpendLimitWindow copy() {
        return new LegacySpendLimitWindow(
                code,
                name,
                attempts,
                maximum,
                entityCode,
                pinned,
                updatedAt,
                currency,
                costCenter,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
