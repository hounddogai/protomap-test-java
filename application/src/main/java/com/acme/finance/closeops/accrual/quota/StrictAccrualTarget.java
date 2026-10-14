package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.text.Text;

/** One strict accrual target, with what the planners need to act on it. */
public final class StrictAccrualTarget {
    private final String code;
    private final String title;
    private final int attempts;
    private final double ceiling;
    private int version;
    private final double taxRate;
    private final int priority;
    private final double cost;
    private final int limit;
    private final String counterparty;
    private StrictAccrualTargetStatus status;

    public StrictAccrualTarget(
            String code,
            String title,
            int attempts,
            double ceiling,
            int version,
            double taxRate,
            int priority,
            double cost,
            int limit,
            String counterparty,
            StrictAccrualTargetStatus status) {
        this.code = code;
        this.title = title;
        this.attempts = attempts;
        this.ceiling = ceiling;
        this.version = version;
        this.taxRate = taxRate;
        this.priority = priority;
        this.cost = cost;
        this.limit = limit;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getPriority() {
        return priority;
    }

    public double getCost() {
        return cost;
    }

    public int getLimit() {
        return limit;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public StrictAccrualTargetStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAccrualTargetStatus status) {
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

    public boolean canMoveTo(StrictAccrualTargetStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == StrictAccrualTargetStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == StrictAccrualTargetStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == StrictAccrualTargetStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(StrictAccrualTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict accrual target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "strict accrual target", code);
    }

    public double adjustedExposure() {
        return Math.round((taxRate + (double) version) * 100.0) / 100.0;
    }

    public StrictAccrualTarget copy() {
        return new StrictAccrualTarget(
                code,
                title,
                attempts,
                ceiling,
                version,
                taxRate,
                priority,
                cost,
                limit,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
