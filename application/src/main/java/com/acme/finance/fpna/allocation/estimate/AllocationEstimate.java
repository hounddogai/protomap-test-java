package com.acme.finance.fpna.allocation.estimate;

import com.acme.finance.kit.text.Text;

/** A allocation estimate. Its code is unique within a tenant. */
public final class AllocationEstimate {
    private String code;
    private String name;
    private final int limit;
    private int batchSize;
    private final double taxRate;
    private final double exposure;
    private AllocationEstimateStatus status;

    public AllocationEstimate(
            String code,
            String name,
            int limit,
            int batchSize,
            double taxRate,
            double exposure,
            AllocationEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.limit = limit;
        this.batchSize = batchSize;
        this.taxRate = taxRate;
        this.exposure = exposure;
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

    public int getLimit() {
        return limit;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getExposure() {
        return exposure;
    }

    public AllocationEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationEstimateStatus status) {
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

    public boolean canMoveTo(AllocationEstimateStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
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
                return next == AllocationEstimateStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AllocationEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "allocation estimate", code);
    }

    public double weightedTotal() {
        return Math.round((taxRate + (double) batchSize) * 100.0) / 100.0;
    }

    public AllocationEstimate copy() {
        return new AllocationEstimate(code, name, limit, batchSize, taxRate, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
