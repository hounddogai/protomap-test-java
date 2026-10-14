package com.acme.finance.spendctl.approvalchain.threshold;

import com.acme.finance.kit.text.Text;

/** A adaptive approval chain threshold as the approval chain team keeps it. */
public final class AdaptiveApprovalChainThreshold {
    private final String code;
    private String name;
    private String timezone;
    private int createdAt;
    private final String notes;
    private double approvalLimit;
    private final String counterparty;
    private final int graceDays;
    private double budget;
    private AdaptiveApprovalChainThresholdStatus status;

    public AdaptiveApprovalChainThreshold(
            String code,
            String name,
            String timezone,
            int createdAt,
            String notes,
            double approvalLimit,
            String counterparty,
            int graceDays,
            double budget,
            AdaptiveApprovalChainThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.timezone = timezone;
        this.createdAt = createdAt;
        this.notes = notes;
        this.approvalLimit = approvalLimit;
        this.counterparty = counterparty;
        this.graceDays = graceDays;
        this.budget = budget;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getNotes() {
        return notes;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public AdaptiveApprovalChainThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveApprovalChainThresholdStatus status) {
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

    public boolean canMoveTo(AdaptiveApprovalChainThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AdaptiveApprovalChainThresholdStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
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

    public void moveTo(AdaptiveApprovalChainThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive approval chain threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "adaptive approval chain threshold", code);
    }

    public double projectedValue() {
        return Math.round(approvalLimit * (double) createdAt * 100.0) / 100.0;
    }

    public AdaptiveApprovalChainThreshold copy() {
        return new AdaptiveApprovalChainThreshold(
                code,
                name,
                timezone,
                createdAt,
                notes,
                approvalLimit,
                counterparty,
                graceDays,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
