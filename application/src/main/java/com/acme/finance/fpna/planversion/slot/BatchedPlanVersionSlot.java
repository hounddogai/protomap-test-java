package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.text.Text;

/** A batched plan version slot. Its code is unique within a tenant. */
public final class BatchedPlanVersionSlot {
    private String code;
    private String name;
    private final double fxRate;
    private final double weight;
    private double interestRate;
    private final int batchSize;
    private final double threshold;
    private final String ledgerCode;
    private final double floorValue;
    private BatchedPlanVersionSlotStatus status;

    public BatchedPlanVersionSlot(
            String code,
            String name,
            double fxRate,
            double weight,
            double interestRate,
            int batchSize,
            double threshold,
            String ledgerCode,
            double floorValue,
            BatchedPlanVersionSlotStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.weight = weight;
        this.interestRate = interestRate;
        this.batchSize = batchSize;
        this.threshold = threshold;
        this.ledgerCode = ledgerCode;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getWeight() {
        return weight;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public BatchedPlanVersionSlotStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPlanVersionSlotStatus status) {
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

    public boolean canMoveTo(BatchedPlanVersionSlotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == BatchedPlanVersionSlotStatus.CANCELLED;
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

    public void moveTo(BatchedPlanVersionSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched plan version slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedVolume() {
        return Math.round(weight * (double) batchSize * 100.0) / 100.0;
    }

    public BatchedPlanVersionSlot copy() {
        return new BatchedPlanVersionSlot(
                code,
                name,
                fxRate,
                weight,
                interestRate,
                batchSize,
                threshold,
                ledgerCode,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
