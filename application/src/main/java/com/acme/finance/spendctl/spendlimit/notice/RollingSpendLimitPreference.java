package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.kit.text.Text;

/** The record of a rolling spend limit preference and its current status. */
public final class RollingSpendLimitPreference {
    private final String code;
    private final String label;
    private double ratio;
    private final double budget;
    private int limit;
    private final boolean visible;
    private RollingSpendLimitPreferenceStatus status;

    public RollingSpendLimitPreference(
            String code,
            String label,
            double ratio,
            double budget,
            int limit,
            boolean visible,
            RollingSpendLimitPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.ratio = ratio;
        this.budget = budget;
        this.limit = limit;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public double getBudget() {
        return budget;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public boolean isVisible() {
        return visible;
    }

    public RollingSpendLimitPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(RollingSpendLimitPreferenceStatus status) {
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

    public boolean canMoveTo(RollingSpendLimitPreferenceStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RollingSpendLimitPreferenceStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == RollingSpendLimitPreferenceStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == RollingSpendLimitPreferenceStatus.SUSPENDED || next == RollingSpendLimitPreferenceStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == RollingSpendLimitPreferenceStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RollingSpendLimitPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling spend limit preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netExposure() {
        return Math.round(budget * ratio * 100.0) / 100.0;
    }

    public RollingSpendLimitPreference copy() {
        return new RollingSpendLimitPreference(code, label, ratio, budget, limit, visible, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
