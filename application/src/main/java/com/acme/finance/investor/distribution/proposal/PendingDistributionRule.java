package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.text.Text;

/** A pending distribution rule. Its code is unique within a tenant. */
public final class PendingDistributionRule {
    private final String code;
    private final String label;
    private final String unit;
    private final double taxRate;
    private final double interestRate;
    private final boolean archived;
    private PendingDistributionRuleStatus status;

    public PendingDistributionRule(
            String code,
            String label,
            String unit,
            double taxRate,
            double interestRate,
            boolean archived,
            PendingDistributionRuleStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.taxRate = taxRate;
        this.interestRate = interestRate;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getUnit() {
        return unit;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isArchived() {
        return archived;
    }

    public PendingDistributionRuleStatus getStatus() {
        return status;
    }

    public void setStatus(PendingDistributionRuleStatus status) {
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

    public boolean canMoveTo(PendingDistributionRuleStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PendingDistributionRuleStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == PendingDistributionRuleStatus.REJECTED;
            }
            case REJECTED -> {
                return next == PendingDistributionRuleStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PendingDistributionRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending distribution rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "pending distribution rule", code);
    }

    public double adjustedTotal() {
        return Math.round(interestRate * taxRate * 100.0) / 100.0;
    }

    public PendingDistributionRule copy() {
        return new PendingDistributionRule(code, label, unit, taxRate, interestRate, archived, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
