package com.acme.finance.spendctl.policybreach.mapping;

import com.acme.finance.kit.text.Text;

/** A tiered policy breach ledger. Its code is unique within a tenant. */
public final class TieredPolicyBreachLedger {
    private final String code;
    private final String label;
    private final double principal;
    private final double weight;
    private final double floorValue;
    private final double budget;
    private final double approvalLimit;
    private final String entityCode;
    private final String segment;
    private final String checksum;
    private final String unit;
    private TieredPolicyBreachLedgerStatus status;

    public TieredPolicyBreachLedger(
            String code,
            String label,
            double principal,
            double weight,
            double floorValue,
            double budget,
            double approvalLimit,
            String entityCode,
            String segment,
            String checksum,
            String unit,
            TieredPolicyBreachLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.weight = weight;
        this.floorValue = floorValue;
        this.budget = budget;
        this.approvalLimit = approvalLimit;
        this.entityCode = entityCode;
        this.segment = segment;
        this.checksum = checksum;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getWeight() {
        return weight;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getBudget() {
        return budget;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getSegment() {
        return segment;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getUnit() {
        return unit;
    }

    public TieredPolicyBreachLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPolicyBreachLedgerStatus status) {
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

    public boolean canMoveTo(TieredPolicyBreachLedgerStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == TieredPolicyBreachLedgerStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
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
                return next == TieredPolicyBreachLedgerStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(TieredPolicyBreachLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered policy breach ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedValue() {
        return Math.round((budget - approvalLimit) * 100.0) / 100.0;
    }

    public TieredPolicyBreachLedger copy() {
        return new TieredPolicyBreachLedger(
                code,
                label,
                principal,
                weight,
                floorValue,
                budget,
                approvalLimit,
                entityCode,
                segment,
                checksum,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
