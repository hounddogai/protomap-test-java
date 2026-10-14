package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.text.Text;

/** One pool notice, with what the planners need to act on it. */
public final class PoolNotice {
    private final String code;
    private final String label;
    private final double weight;
    private final String locale;
    private final double budget;
    private final int capacity;
    private PoolNoticeStatus status;

    public PoolNotice(
            String code,
            String label,
            double weight,
            String locale,
            double budget,
            int capacity,
            PoolNoticeStatus status) {
        this.code = code;
        this.label = label;
        this.weight = weight;
        this.locale = locale;
        this.budget = budget;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getWeight() {
        return weight;
    }

    public String getLocale() {
        return locale;
    }

    public double getBudget() {
        return budget;
    }

    public int getCapacity() {
        return capacity;
    }

    public PoolNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(PoolNoticeStatus status) {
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

    public boolean canMoveTo(PoolNoticeStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == PoolNoticeStatus.READY || next == PoolNoticeStatus.DRAINING;
            }
            case READY -> {
                return next == PoolNoticeStatus.DRAINING || next == PoolNoticeStatus.STOPPED;
            }
            case DRAINING -> {
                return next == PoolNoticeStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PoolNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedLoad() {
        return Math.round((weight - (double) capacity) * 100.0) / 100.0;
    }

    public PoolNotice copy() {
        return new PoolNotice(code, label, weight, locale, budget, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
