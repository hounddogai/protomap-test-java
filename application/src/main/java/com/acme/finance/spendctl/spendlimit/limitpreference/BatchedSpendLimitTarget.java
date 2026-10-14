package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.text.Text;

/** A batched spend limit target as the spend limit team keeps it. */
public final class BatchedSpendLimitTarget {
    private final String code;
    private String title;
    private double ratio;
    private final double score;
    private final String invoiceRef;
    private String costCenter;
    private final int attempts;
    private final double amount;
    private final String unit;
    private BatchedSpendLimitTargetStatus status;

    public BatchedSpendLimitTarget(
            String code,
            String title,
            double ratio,
            double score,
            String invoiceRef,
            String costCenter,
            int attempts,
            double amount,
            String unit,
            BatchedSpendLimitTargetStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.score = score;
        this.invoiceRef = invoiceRef;
        this.costCenter = costCenter;
        this.attempts = attempts;
        this.amount = amount;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public double getScore() {
        return score;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getAmount() {
        return amount;
    }

    public String getUnit() {
        return unit;
    }

    public BatchedSpendLimitTargetStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedSpendLimitTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedSpendLimitTargetStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BatchedSpendLimitTargetStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedSpendLimitTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched spend limit target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveVolume() {
        return Math.round((score + ratio) * 100.0) / 100.0;
    }

    public BatchedSpendLimitTarget copy() {
        return new BatchedSpendLimitTarget(
                code,
                title,
                ratio,
                score,
                invoiceRef,
                costCenter,
                attempts,
                amount,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
