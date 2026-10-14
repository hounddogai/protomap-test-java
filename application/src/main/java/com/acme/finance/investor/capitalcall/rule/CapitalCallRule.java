package com.acme.finance.investor.capitalcall.rule;

import com.acme.finance.kit.text.Text;

/** A capital call rule as the capital call team keeps it. */
public final class CapitalCallRule {
    private String code;
    private String label;
    private String ledgerCode;
    private final int retries;
    private final boolean archived;
    private final double ratio;
    private final double discount;
    private final boolean visible;
    private final double principal;
    private final double approvalLimit;
    private final String reviewer;
    private CapitalCallRuleStatus status;

    public CapitalCallRule(
            String code,
            String label,
            String ledgerCode,
            int retries,
            boolean archived,
            double ratio,
            double discount,
            boolean visible,
            double principal,
            double approvalLimit,
            String reviewer,
            CapitalCallRuleStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.retries = retries;
        this.archived = archived;
        this.ratio = ratio;
        this.discount = discount;
        this.visible = visible;
        this.principal = principal;
        this.approvalLimit = approvalLimit;
        this.reviewer = reviewer;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getRetries() {
        return retries;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getRatio() {
        return ratio;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public CapitalCallRuleStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallRuleStatus status) {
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

    public boolean canMoveTo(CapitalCallRuleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == CapitalCallRuleStatus.APPROVED || next == CapitalCallRuleStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == CapitalCallRuleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedExposure() {
        return Math.round((principal + discount) * 100.0) / 100.0;
    }

    public CapitalCallRule copy() {
        return new CapitalCallRule(
                code,
                label,
                ledgerCode,
                retries,
                archived,
                ratio,
                discount,
                visible,
                principal,
                approvalLimit,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
