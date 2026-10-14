package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.text.Text;

/** A global amortization estimate. Its code is unique within a tenant. */
public final class GlobalAmortizationEstimate {
    private final String code;
    private final String label;
    private final boolean visible;
    private final String ownerId;
    private final double budget;
    private final String channel;
    private final double exposure;
    private final double interestRate;
    private final int durationMinutes;
    private int expiresAt;
    private GlobalAmortizationEstimateStatus status;

    public GlobalAmortizationEstimate(
            String code,
            String label,
            boolean visible,
            String ownerId,
            double budget,
            String channel,
            double exposure,
            double interestRate,
            int durationMinutes,
            int expiresAt,
            GlobalAmortizationEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.ownerId = ownerId;
        this.budget = budget;
        this.channel = channel;
        this.exposure = exposure;
        this.interestRate = interestRate;
        this.durationMinutes = durationMinutes;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getBudget() {
        return budget;
    }

    public String getChannel() {
        return channel;
    }

    public double getExposure() {
        return exposure;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public GlobalAmortizationEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalAmortizationEstimateStatus status) {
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

    public boolean canMoveTo(GlobalAmortizationEstimateStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == GlobalAmortizationEstimateStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(GlobalAmortizationEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global amortization estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "global amortization estimate", code);
    }

    public double projectedLoad() {
        return Math.round(exposure * interestRate * 100.0) / 100.0;
    }

    public GlobalAmortizationEstimate copy() {
        return new GlobalAmortizationEstimate(
                code,
                label,
                visible,
                ownerId,
                budget,
                channel,
                exposure,
                interestRate,
                durationMinutes,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
