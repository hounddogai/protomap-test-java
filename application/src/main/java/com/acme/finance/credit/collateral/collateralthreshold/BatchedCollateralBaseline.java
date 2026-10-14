package com.acme.finance.credit.collateral.collateralthreshold;

import com.acme.finance.kit.text.Text;

/** A batched collateral baseline. Its code is unique within a tenant. */
public final class BatchedCollateralBaseline {
    private final String code;
    private String title;
    private double budget;
    private double ceiling;
    private String externalRef;
    private String channel;
    private final String glAccount;
    private BatchedCollateralBaselineStatus status;

    public BatchedCollateralBaseline(
            String code,
            String title,
            double budget,
            double ceiling,
            String externalRef,
            String channel,
            String glAccount,
            BatchedCollateralBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.budget = budget;
        this.ceiling = ceiling;
        this.externalRef = externalRef;
        this.channel = channel;
        this.glAccount = glAccount;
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

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public BatchedCollateralBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCollateralBaselineStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedCollateralBaselineStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == BatchedCollateralBaselineStatus.ACTIVE || next == BatchedCollateralBaselineStatus.CLOSED;
            }
            case PENDING -> {
                return next == BatchedCollateralBaselineStatus.ACTIVE || next == BatchedCollateralBaselineStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == BatchedCollateralBaselineStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(BatchedCollateralBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched collateral baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedLoad() {
        return Math.round((ceiling - budget) * 100.0) / 100.0;
    }

    public BatchedCollateralBaseline copy() {
        return new BatchedCollateralBaseline(code, title, budget, ceiling, externalRef, channel, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
