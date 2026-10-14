package com.acme.finance.revrec.contract.variance;

import com.acme.finance.kit.text.Text;

/** The record of a contract checkpoint and its current status. */
public final class ContractCheckpoint {
    private final String code;
    private final String label;
    private int expiresAt;
    private final String region;
    private final int updatedAt;
    private final double floorValue;
    private final String ledgerCode;
    private ContractCheckpointStatus status;

    public ContractCheckpoint(
            String code,
            String label,
            int expiresAt,
            String region,
            int updatedAt,
            double floorValue,
            String ledgerCode,
            ContractCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.region = region;
        this.updatedAt = updatedAt;
        this.floorValue = floorValue;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getRegion() {
        return region;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public ContractCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ContractCheckpointStatus status) {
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

    public boolean canMoveTo(ContractCheckpointStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ContractCheckpointStatus.IN_PROGRESS || next == ContractCheckpointStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == ContractCheckpointStatus.IN_PROGRESS || next == ContractCheckpointStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == ContractCheckpointStatus.COMPLETED || next == ContractCheckpointStatus.CANCELLED;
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

    public void moveTo(ContractCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedValue() {
        return Math.round(((double) expiresAt + (double) updatedAt) * 100.0) / 100.0;
    }

    public ContractCheckpoint copy() {
        return new ContractCheckpoint(code, label, expiresAt, region, updatedAt, floorValue, ledgerCode, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
