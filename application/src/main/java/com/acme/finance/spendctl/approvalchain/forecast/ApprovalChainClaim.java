package com.acme.finance.spendctl.approvalchain.forecast;

import com.acme.finance.kit.text.Text;

/** A approval chain claim as the approval chain team keeps it. */
public final class ApprovalChainClaim {
    private final String code;
    private String label;
    private final String ledgerCode;
    private int quantity;
    private final boolean active;
    private String summary;
    private ApprovalChainClaimStatus status;

    public ApprovalChainClaim(
            String code,
            String label,
            String ledgerCode,
            int quantity,
            boolean active,
            String summary,
            ApprovalChainClaimStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.quantity = quantity;
        this.active = active;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public boolean isActive() {
        return active;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public ApprovalChainClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ApprovalChainClaimStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ApprovalChainClaimStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public ApprovalChainClaim copy() {
        return new ApprovalChainClaim(code, label, ledgerCode, quantity, active, summary, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
