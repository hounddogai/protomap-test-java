package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.text.Text;

/** A purchase card rule. Its code is unique within a tenant. */
public final class PurchaseCardRule {
    private final String code;
    private String title;
    private String glAccount;
    private final String costCenter;
    private final double approvalLimit;
    private final boolean approved;
    private final double principal;
    private final int sequence;
    private PurchaseCardRuleStatus status;

    public PurchaseCardRule(
            String code,
            String title,
            String glAccount,
            String costCenter,
            double approvalLimit,
            boolean approved,
            double principal,
            int sequence,
            PurchaseCardRuleStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.costCenter = costCenter;
        this.approvalLimit = approvalLimit;
        this.approved = approved;
        this.principal = principal;
        this.sequence = sequence;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getSequence() {
        return sequence;
    }

    public PurchaseCardRuleStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardRuleStatus status) {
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

    public boolean canMoveTo(PurchaseCardRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PurchaseCardRuleStatus.COMPLETED || next == PurchaseCardRuleStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == PurchaseCardRuleStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == PurchaseCardRuleStatus.CANCELLED;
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

    public void moveTo(PurchaseCardRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netValue() {
        return Math.round(principal * (double) sequence * 100.0) / 100.0;
    }

    public PurchaseCardRule copy() {
        return new PurchaseCardRule(
                code,
                title,
                glAccount,
                costCenter,
                approvalLimit,
                approved,
                principal,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
