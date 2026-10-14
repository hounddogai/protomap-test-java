package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.text.Text;

/** The record of a global purchase card quota and its current status. */
public final class GlobalPurchaseCardQuota {
    private final String code;
    private final String name;
    private final String label;
    private final int sequence;
    private final double ceiling;
    private final double maximum;
    private int tenorDays;
    private final int retries;
    private String reviewer;
    private final double budget;
    private GlobalPurchaseCardQuotaStatus status;

    public GlobalPurchaseCardQuota(
            String code,
            String name,
            String label,
            int sequence,
            double ceiling,
            double maximum,
            int tenorDays,
            int retries,
            String reviewer,
            double budget,
            GlobalPurchaseCardQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.sequence = sequence;
        this.ceiling = ceiling;
        this.maximum = maximum;
        this.tenorDays = tenorDays;
        this.retries = retries;
        this.reviewer = reviewer;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLabel() {
        return label;
    }

    public int getSequence() {
        return sequence;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getRetries() {
        return retries;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public double getBudget() {
        return budget;
    }

    public GlobalPurchaseCardQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalPurchaseCardQuotaStatus status) {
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

    public boolean canMoveTo(GlobalPurchaseCardQuotaStatus next) {
        switch (status) {
            case NEW -> {
                return next == GlobalPurchaseCardQuotaStatus.RUNNING || next == GlobalPurchaseCardQuotaStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == GlobalPurchaseCardQuotaStatus.FAILED;
            }
            case DONE -> {
                return next == GlobalPurchaseCardQuotaStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(GlobalPurchaseCardQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global purchase card quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "global purchase card quota", code);
    }

    public double effectiveExposure() {
        return Math.round(budget * (double) tenorDays * 100.0) / 100.0;
    }

    public GlobalPurchaseCardQuota copy() {
        return new GlobalPurchaseCardQuota(
                code,
                name,
                label,
                sequence,
                ceiling,
                maximum,
                tenorDays,
                retries,
                reviewer,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
