package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.text.Text;

/** A fallback right of use budget. Its code is unique within a tenant. */
public final class FallbackRightOfUseBudget {
    private String code;
    private final String label;
    private String summary;
    private double ratio;
    private final double approvalLimit;
    private final double ceiling;
    private FallbackRightOfUseBudgetStatus status;

    public FallbackRightOfUseBudget(
            String code,
            String label,
            String summary,
            double ratio,
            double approvalLimit,
            double ceiling,
            FallbackRightOfUseBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.ratio = ratio;
        this.approvalLimit = approvalLimit;
        this.ceiling = ceiling;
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

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getCeiling() {
        return ceiling;
    }

    public FallbackRightOfUseBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackRightOfUseBudgetStatus status) {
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

    public boolean canMoveTo(FallbackRightOfUseBudgetStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FallbackRightOfUseBudgetStatus.IN_PROGRESS || next == FallbackRightOfUseBudgetStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == FallbackRightOfUseBudgetStatus.IN_PROGRESS || next == FallbackRightOfUseBudgetStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == FallbackRightOfUseBudgetStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == FallbackRightOfUseBudgetStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FallbackRightOfUseBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback right of use budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback right of use budget", code);
    }

    public double weightedTotal() {
        return Math.round((ratio - ceiling) * 100.0) / 100.0;
    }

    public FallbackRightOfUseBudget copy() {
        return new FallbackRightOfUseBudget(code, label, summary, ratio, approvalLimit, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
