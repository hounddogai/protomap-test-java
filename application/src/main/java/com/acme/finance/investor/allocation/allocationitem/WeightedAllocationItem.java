package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.text.Text;

/** One weighted allocation item, with what the planners need to act on it. */
public final class WeightedAllocationItem {
    private final String code;
    private final String label;
    private final int batchSize;
    private final double approvalLimit;
    private final boolean visible;
    private final double floorValue;
    private final boolean archived;
    private final int quantity;
    private final String fiscalPeriod;
    private final String checksum;
    private WeightedAllocationItemStatus status;

    public WeightedAllocationItem(
            String code,
            String label,
            int batchSize,
            double approvalLimit,
            boolean visible,
            double floorValue,
            boolean archived,
            int quantity,
            String fiscalPeriod,
            String checksum,
            WeightedAllocationItemStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.approvalLimit = approvalLimit;
        this.visible = visible;
        this.floorValue = floorValue;
        this.archived = archived;
        this.quantity = quantity;
        this.fiscalPeriod = fiscalPeriod;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getChecksum() {
        return checksum;
    }

    public WeightedAllocationItemStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedAllocationItemStatus status) {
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

    public boolean canMoveTo(WeightedAllocationItemStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == WeightedAllocationItemStatus.ACTIVE;
            }
            case PENDING -> {
                return next == WeightedAllocationItemStatus.ACTIVE || next == WeightedAllocationItemStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == WeightedAllocationItemStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == WeightedAllocationItemStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(WeightedAllocationItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted allocation item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedVolume() {
        return Math.round(floorValue * (double) quantity * 100.0) / 100.0;
    }

    public WeightedAllocationItem copy() {
        return new WeightedAllocationItem(
                code,
                label,
                batchSize,
                approvalLimit,
                visible,
                floorValue,
                archived,
                quantity,
                fiscalPeriod,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
