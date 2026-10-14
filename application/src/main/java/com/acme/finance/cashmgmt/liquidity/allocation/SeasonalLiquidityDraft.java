package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.text.Text;

/** A seasonal liquidity draft. Its code is unique within a tenant. */
public final class SeasonalLiquidityDraft {
    private final String code;
    private final String label;
    private final int priority;
    private final String title;
    private final double cost;
    private final String currency;
    private final double approvalLimit;
    private final double amount;
    private final int retries;
    private final String source;
    private SeasonalLiquidityDraftStatus status;

    public SeasonalLiquidityDraft(
            String code,
            String label,
            int priority,
            String title,
            double cost,
            String currency,
            double approvalLimit,
            double amount,
            int retries,
            String source,
            SeasonalLiquidityDraftStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.title = title;
        this.cost = cost;
        this.currency = currency;
        this.approvalLimit = approvalLimit;
        this.amount = amount;
        this.retries = retries;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getPriority() {
        return priority;
    }

    public String getTitle() {
        return title;
    }

    public double getCost() {
        return cost;
    }

    public String getCurrency() {
        return currency;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getAmount() {
        return amount;
    }

    public int getRetries() {
        return retries;
    }

    public String getSource() {
        return source;
    }

    public SeasonalLiquidityDraftStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalLiquidityDraftStatus status) {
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

    public boolean canMoveTo(SeasonalLiquidityDraftStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == SeasonalLiquidityDraftStatus.DONE || next == SeasonalLiquidityDraftStatus.FAILED;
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

    public void moveTo(SeasonalLiquidityDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal liquidity draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedVolume() {
        return Math.round(((double) priority - amount) * 100.0) / 100.0;
    }

    public SeasonalLiquidityDraft copy() {
        return new SeasonalLiquidityDraft(
                code,
                label,
                priority,
                title,
                cost,
                currency,
                approvalLimit,
                amount,
                retries,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
