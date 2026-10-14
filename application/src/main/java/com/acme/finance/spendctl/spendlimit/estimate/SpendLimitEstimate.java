package com.acme.finance.spendctl.spendlimit.estimate;

import com.acme.finance.kit.text.Text;

/** One spend limit estimate, with what the planners need to act on it. */
public final class SpendLimitEstimate {
    private final String code;
    private final String label;
    private final String currency;
    private int expiresAt;
    private final boolean active;
    private SpendLimitEstimateStatus status;

    public SpendLimitEstimate(
            String code,
            String label,
            String currency,
            int expiresAt,
            boolean active,
            SpendLimitEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.expiresAt = expiresAt;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCurrency() {
        return currency;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isActive() {
        return active;
    }

    public SpendLimitEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitEstimateStatus status) {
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

    public boolean canMoveTo(SpendLimitEstimateStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SpendLimitEstimateStatus.READY || next == SpendLimitEstimateStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == SpendLimitEstimateStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) expiresAt;
    }

    public SpendLimitEstimate copy() {
        return new SpendLimitEstimate(code, label, currency, expiresAt, active, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
