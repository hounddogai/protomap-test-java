package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.kit.text.Text;

/** A approval chain threshold as the approval chain team keeps it. */
public final class ApprovalChainThreshold {
    private String code;
    private final String label;
    private int createdAt;
    private final boolean approved;
    private final boolean active;
    private final String summary;
    private String fiscalPeriod;
    private ApprovalChainThresholdStatus status;

    public ApprovalChainThreshold(
            String code,
            String label,
            int createdAt,
            boolean approved,
            boolean active,
            String summary,
            String fiscalPeriod,
            ApprovalChainThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.approved = approved;
        this.active = active;
        this.summary = summary;
        this.fiscalPeriod = fiscalPeriod;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isActive() {
        return active;
    }

    public String getSummary() {
        return summary;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public ApprovalChainThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ApprovalChainThresholdStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ApprovalChainThresholdStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "approval chain threshold", code);
    }

    public double measuredValue() {
        return (double) createdAt;
    }

    public ApprovalChainThreshold copy() {
        return new ApprovalChainThreshold(code, label, createdAt, approved, active, summary, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
