package com.acme.finance.spendctl.purchasecard.profile;

import com.acme.finance.kit.text.Text;

/** A purchase card baseline as the purchase card team keeps it. */
public final class PurchaseCardBaseline {
    private final String code;
    private final String name;
    private final double margin;
    private final String externalRef;
    private final double score;
    private final double ceiling;
    private final double approvalLimit;
    private final int retries;
    private final String unit;
    private PurchaseCardBaselineStatus status;

    public PurchaseCardBaseline(
            String code,
            String name,
            double margin,
            String externalRef,
            double score,
            double ceiling,
            double approvalLimit,
            int retries,
            String unit,
            PurchaseCardBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.margin = margin;
        this.externalRef = externalRef;
        this.score = score;
        this.ceiling = ceiling;
        this.approvalLimit = approvalLimit;
        this.retries = retries;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMargin() {
        return margin;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getScore() {
        return score;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getRetries() {
        return retries;
    }

    public String getUnit() {
        return unit;
    }

    public PurchaseCardBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardBaselineStatus status) {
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

    public boolean canMoveTo(PurchaseCardBaselineStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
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
                return next == PurchaseCardBaselineStatus.DONE || next == PurchaseCardBaselineStatus.FAILED;
            }
            case DONE -> {
                return next == PurchaseCardBaselineStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveVolume() {
        return Math.round(((double) retries + approvalLimit) * 100.0) / 100.0;
    }

    public PurchaseCardBaseline copy() {
        return new PurchaseCardBaseline(
                code,
                name,
                margin,
                externalRef,
                score,
                ceiling,
                approvalLimit,
                retries,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
