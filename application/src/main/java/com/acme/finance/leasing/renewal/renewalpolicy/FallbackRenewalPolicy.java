package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.text.Text;

/** One fallback renewal policy, with what the planners need to act on it. */
public final class FallbackRenewalPolicy {
    private final String code;
    private final String label;
    private final int attempts;
    private final double cost;
    private final String unit;
    private double floorValue;
    private final int graceDays;
    private String timezone;
    private FallbackRenewalPolicyStatus status;

    public FallbackRenewalPolicy(
            String code,
            String label,
            int attempts,
            double cost,
            String unit,
            double floorValue,
            int graceDays,
            String timezone,
            FallbackRenewalPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.cost = cost;
        this.unit = unit;
        this.floorValue = floorValue;
        this.graceDays = graceDays;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getCost() {
        return cost;
    }

    public String getUnit() {
        return unit;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public FallbackRenewalPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackRenewalPolicyStatus status) {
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

    public boolean canMoveTo(FallbackRenewalPolicyStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FallbackRenewalPolicyStatus.REJECTED;
            }
            case APPROVED -> {
                return next == FallbackRenewalPolicyStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackRenewalPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback renewal policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netValue() {
        return Math.round((cost + (double) graceDays) * 100.0) / 100.0;
    }

    public FallbackRenewalPolicy copy() {
        return new FallbackRenewalPolicy(code, label, attempts, cost, unit, floorValue, graceDays, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
