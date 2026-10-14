package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.text.Text;

/** A period close agreement as the period close team keeps it. */
public final class PeriodCloseAgreement {
    private final String code;
    private final String name;
    private final double cost;
    private final int batchSize;
    private int version;
    private final double floorValue;
    private final boolean active;
    private PeriodCloseAgreementStatus status;

    public PeriodCloseAgreement(
            String code,
            String name,
            double cost,
            int batchSize,
            int version,
            double floorValue,
            boolean active,
            PeriodCloseAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.cost = cost;
        this.batchSize = batchSize;
        this.version = version;
        this.floorValue = floorValue;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getCost() {
        return cost;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isActive() {
        return active;
    }

    public PeriodCloseAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseAgreementStatus status) {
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

    public boolean canMoveTo(PeriodCloseAgreementStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PeriodCloseAgreementStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == PeriodCloseAgreementStatus.REJECTED || next == PeriodCloseAgreementStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == PeriodCloseAgreementStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PeriodCloseAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "period close agreement", code);
    }

    public double netVolume() {
        return Math.round(((double) batchSize - (double) version) * 100.0) / 100.0;
    }

    public PeriodCloseAgreement copy() {
        return new PeriodCloseAgreement(code, name, cost, batchSize, version, floorValue, active, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
