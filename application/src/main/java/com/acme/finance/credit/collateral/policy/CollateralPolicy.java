package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.text.Text;

/** The record of a collateral policy and its current status. */
public final class CollateralPolicy {
    private final String code;
    private final String label;
    private final int retries;
    private final String title;
    private final int durationMinutes;
    private CollateralPolicyStatus status;

    public CollateralPolicy(
            String code,
            String label,
            int retries,
            String title,
            int durationMinutes,
            CollateralPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRetries() {
        return retries;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public CollateralPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralPolicyStatus status) {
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

    public boolean canMoveTo(CollateralPolicyStatus next) {
        switch (status) {
            case NEW -> {
                return next == CollateralPolicyStatus.DONE || next == CollateralPolicyStatus.FAILED;
            }
            case QUEUED -> {
                return next == CollateralPolicyStatus.FAILED;
            }
            case RUNNING -> {
                return next == CollateralPolicyStatus.DONE;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CollateralPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "collateral policy", code);
    }

    public double weightedValue() {
        return Math.round(((double) durationMinutes - (double) retries) * 100.0) / 100.0;
    }

    public CollateralPolicy copy() {
        return new CollateralPolicy(code, label, retries, title, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
