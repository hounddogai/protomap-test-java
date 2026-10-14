package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.text.Text;

/** A contract target as the contract team keeps it. */
public final class ContractTarget {
    private final String code;
    private final String label;
    private int revision;
    private final int tenorDays;
    private final double ceiling;
    private final String ledgerCode;
    private final int priority;
    private final int valueDate;
    private final int retries;
    private final double weight;
    private ContractTargetStatus status;

    public ContractTarget(
            String code,
            String label,
            int revision,
            int tenorDays,
            double ceiling,
            String ledgerCode,
            int priority,
            int valueDate,
            int retries,
            double weight,
            ContractTargetStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.tenorDays = tenorDays;
        this.ceiling = ceiling;
        this.ledgerCode = ledgerCode;
        this.priority = priority;
        this.valueDate = valueDate;
        this.retries = retries;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getPriority() {
        return priority;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getRetries() {
        return retries;
    }

    public double getWeight() {
        return weight;
    }

    public ContractTargetStatus getStatus() {
        return status;
    }

    public void setStatus(ContractTargetStatus status) {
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

    public boolean canMoveTo(ContractTargetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ContractTargetStatus.REJECTED;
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

    public void moveTo(ContractTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "contract target", code);
    }

    public double adjustedLoad() {
        return Math.round((double) priority * weight * 100.0) / 100.0;
    }

    public ContractTarget copy() {
        return new ContractTarget(
                code,
                label,
                revision,
                tenorDays,
                ceiling,
                ledgerCode,
                priority,
                valueDate,
                retries,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
