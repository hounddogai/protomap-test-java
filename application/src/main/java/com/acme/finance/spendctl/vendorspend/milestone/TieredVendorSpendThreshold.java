package com.acme.finance.spendctl.vendorspend.milestone;

import com.acme.finance.kit.text.Text;

/** One tiered vendor spend threshold, with what the planners need to act on it. */
public final class TieredVendorSpendThreshold {
    private final String code;
    private String name;
    private final String description;
    private final int batchSize;
    private final double cost;
    private double approvalLimit;
    private TieredVendorSpendThresholdStatus status;

    public TieredVendorSpendThreshold(
            String code,
            String name,
            String description,
            int batchSize,
            double cost,
            double approvalLimit,
            TieredVendorSpendThresholdStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.batchSize = batchSize;
        this.cost = cost;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getCost() {
        return cost;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public TieredVendorSpendThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(TieredVendorSpendThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredVendorSpendThresholdStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == TieredVendorSpendThresholdStatus.DRAINING || next == TieredVendorSpendThresholdStatus.STOPPED;
            }
            case DRAINING -> {
                return next == TieredVendorSpendThresholdStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(TieredVendorSpendThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered vendor spend threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedVolume() {
        return Math.round((approvalLimit + cost) * 100.0) / 100.0;
    }

    public TieredVendorSpendThreshold copy() {
        return new TieredVendorSpendThreshold(code, name, description, batchSize, cost, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
