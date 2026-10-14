package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive sweep policy and its current status. */
public final class AdaptiveSweepPolicy {
    private String code;
    private String label;
    private final double amount;
    private int limit;
    private final String phone;
    private final int capacity;
    private final int attempts;
    private AdaptiveSweepPolicyStatus status;

    public AdaptiveSweepPolicy(
            String code,
            String label,
            double amount,
            int limit,
            String phone,
            int capacity,
            int attempts,
            AdaptiveSweepPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.amount = amount;
        this.limit = limit;
        this.phone = phone;
        this.capacity = capacity;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getAmount() {
        return amount;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getPhone() {
        return phone;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getAttempts() {
        return attempts;
    }

    public AdaptiveSweepPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveSweepPolicyStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveSweepPolicyStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AdaptiveSweepPolicyStatus.REJECTED || next == AdaptiveSweepPolicyStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == AdaptiveSweepPolicyStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveSweepPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive sweep policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedExposure() {
        return Math.round(((double) capacity + amount) * 100.0) / 100.0;
    }

    public AdaptiveSweepPolicy copy() {
        return new AdaptiveSweepPolicy(code, label, amount, limit, phone, capacity, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
