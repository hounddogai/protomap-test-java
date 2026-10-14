package com.acme.finance.spendctl.approvalchain.quota;

import com.acme.finance.kit.text.Text;

/** A global approval chain allocation as the approval chain team keeps it. */
public final class GlobalApprovalChainAllocation {
    private final String code;
    private final String title;
    private final double margin;
    private final boolean approved;
    private final String summary;
    private final String timezone;
    private int expiresAt;
    private final String counterparty;
    private final double budget;
    private final double principal;
    private GlobalApprovalChainAllocationStatus status;

    public GlobalApprovalChainAllocation(
            String code,
            String title,
            double margin,
            boolean approved,
            String summary,
            String timezone,
            int expiresAt,
            String counterparty,
            double budget,
            double principal,
            GlobalApprovalChainAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.approved = approved;
        this.summary = summary;
        this.timezone = timezone;
        this.expiresAt = expiresAt;
        this.counterparty = counterparty;
        this.budget = budget;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMargin() {
        return margin;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getSummary() {
        return summary;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getBudget() {
        return budget;
    }

    public double getPrincipal() {
        return principal;
    }

    public GlobalApprovalChainAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalApprovalChainAllocationStatus status) {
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

    public boolean canMoveTo(GlobalApprovalChainAllocationStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == GlobalApprovalChainAllocationStatus.COMPLETED || next == GlobalApprovalChainAllocationStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == GlobalApprovalChainAllocationStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(GlobalApprovalChainAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global approval chain allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "global approval chain allocation", code);
    }

    public double adjustedTotal() {
        return Math.round(((double) expiresAt - margin) * 100.0) / 100.0;
    }

    public GlobalApprovalChainAllocation copy() {
        return new GlobalApprovalChainAllocation(
                code,
                title,
                margin,
                approved,
                summary,
                timezone,
                expiresAt,
                counterparty,
                budget,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
