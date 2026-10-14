package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.text.Text;

/** One commitment threshold, with what the planners need to act on it. */
public final class CommitmentThreshold {
    private final String code;
    private final String label;
    private final double margin;
    private final int priority;
    private final String fiscalPeriod;
    private int expiresAt;
    private final int retries;
    private final double interestRate;
    private final double minimum;
    private final int updatedAt;
    private CommitmentThresholdStatus status;

    public CommitmentThreshold(
            String code,
            String label,
            double margin,
            int priority,
            String fiscalPeriod,
            int expiresAt,
            int retries,
            double interestRate,
            double minimum,
            int updatedAt,
            CommitmentThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.margin = margin;
        this.priority = priority;
        this.fiscalPeriod = fiscalPeriod;
        this.expiresAt = expiresAt;
        this.retries = retries;
        this.interestRate = interestRate;
        this.minimum = minimum;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMargin() {
        return margin;
    }

    public int getPriority() {
        return priority;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getRetries() {
        return retries;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public CommitmentThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentThresholdStatus status) {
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

    public boolean canMoveTo(CommitmentThresholdStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == CommitmentThresholdStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == CommitmentThresholdStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedLoad() {
        return Math.round(((double) updatedAt - (double) expiresAt) * 100.0) / 100.0;
    }

    public CommitmentThreshold copy() {
        return new CommitmentThreshold(
                code,
                label,
                margin,
                priority,
                fiscalPeriod,
                expiresAt,
                retries,
                interestRate,
                minimum,
                updatedAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
