package com.acme.finance.investor.capitalcall.agreement;

import com.acme.finance.kit.text.Text;

/** A manual capital call mapping as the capital call team keeps it. */
public final class ManualCapitalCallMapping {
    private final String code;
    private final String label;
    private final boolean approved;
    private final int batchSize;
    private final String ledgerCode;
    private final String ownerId;
    private ManualCapitalCallMappingStatus status;

    public ManualCapitalCallMapping(
            String code,
            String label,
            boolean approved,
            int batchSize,
            String ledgerCode,
            String ownerId,
            ManualCapitalCallMappingStatus status) {
        this.code = code;
        this.label = label;
        this.approved = approved;
        this.batchSize = batchSize;
        this.ledgerCode = ledgerCode;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public ManualCapitalCallMappingStatus getStatus() {
        return status;
    }

    public void setStatus(ManualCapitalCallMappingStatus status) {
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

    public boolean canMoveTo(ManualCapitalCallMappingStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ManualCapitalCallMappingStatus.IN_PROGRESS || next == ManualCapitalCallMappingStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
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
                return next == ManualCapitalCallMappingStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ManualCapitalCallMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual capital call mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "manual capital call mapping", code);
    }

    public double measuredValue() {
        return (double) batchSize;
    }

    public ManualCapitalCallMapping copy() {
        return new ManualCapitalCallMapping(code, label, approved, batchSize, ledgerCode, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
