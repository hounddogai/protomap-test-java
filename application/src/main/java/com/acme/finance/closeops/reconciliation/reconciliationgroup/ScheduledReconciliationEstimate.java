package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.text.Text;

/** One scheduled reconciliation estimate, with what the planners need to act on it. */
public final class ScheduledReconciliationEstimate {
    private final String code;
    private final String name;
    private final double discount;
    private final int windowDays;
    private final int retries;
    private final String reviewer;
    private final double interestRate;
    private ScheduledReconciliationEstimateStatus status;

    public ScheduledReconciliationEstimate(
            String code,
            String name,
            double discount,
            int windowDays,
            int retries,
            String reviewer,
            double interestRate,
            ScheduledReconciliationEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.windowDays = windowDays;
        this.retries = retries;
        this.reviewer = reviewer;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getRetries() {
        return retries;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public ScheduledReconciliationEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledReconciliationEstimateStatus status) {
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

    public boolean canMoveTo(ScheduledReconciliationEstimateStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ScheduledReconciliationEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled reconciliation estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round(((double) retries + discount) * 100.0) / 100.0;
    }

    public ScheduledReconciliationEstimate copy() {
        return new ScheduledReconciliationEstimate(
                code,
                name,
                discount,
                windowDays,
                retries,
                reviewer,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
