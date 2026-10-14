package com.acme.finance.cashmgmt.cashposition.overrideitem;

import com.acme.finance.kit.text.Text;

/** One cash position override, with what the planners need to act on it. */
public final class CashPositionOverride {
    private final String code;
    private final String title;
    private int expiresAt;
    private final int createdAt;
    private final int sequence;
    private final double cost;
    private final String summary;
    private CashPositionOverrideStatus status;

    public CashPositionOverride(
            String code,
            String title,
            int expiresAt,
            int createdAt,
            int sequence,
            double cost,
            String summary,
            CashPositionOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.createdAt = createdAt;
        this.sequence = sequence;
        this.cost = cost;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public int getSequence() {
        return sequence;
    }

    public double getCost() {
        return cost;
    }

    public String getSummary() {
        return summary;
    }

    public CashPositionOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionOverrideStatus status) {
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

    public boolean canMoveTo(CashPositionOverrideStatus next) {
        switch (status) {
            case NEW -> {
                return next == CashPositionOverrideStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == CashPositionOverrideStatus.DONE || next == CashPositionOverrideStatus.FAILED;
            }
            case DONE -> {
                return next == CashPositionOverrideStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CashPositionOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedExposure() {
        return Math.round(((double) createdAt + cost) * 100.0) / 100.0;
    }

    public CashPositionOverride copy() {
        return new CashPositionOverride(code, title, expiresAt, createdAt, sequence, cost, summary, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
