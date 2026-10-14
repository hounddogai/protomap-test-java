package com.acme.finance.cashmgmt.cashposition.positionrule;

import com.acme.finance.kit.text.Text;

/** The record of a batched cash position adjustment and its current status. */
public final class BatchedCashPositionAdjustment {
    private final String code;
    private final String label;
    private final String source;
    private final double minimum;
    private final boolean visible;
    private final String phone;
    private final int priority;
    private final String checksum;
    private int createdAt;
    private final String segment;
    private BatchedCashPositionAdjustmentStatus status;

    public BatchedCashPositionAdjustment(
            String code,
            String label,
            String source,
            double minimum,
            boolean visible,
            String phone,
            int priority,
            String checksum,
            int createdAt,
            String segment,
            BatchedCashPositionAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.minimum = minimum;
        this.visible = visible;
        this.phone = phone;
        this.priority = priority;
        this.checksum = checksum;
        this.createdAt = createdAt;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getPhone() {
        return phone;
    }

    public int getPriority() {
        return priority;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getSegment() {
        return segment;
    }

    public BatchedCashPositionAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCashPositionAdjustmentStatus status) {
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

    public boolean canMoveTo(BatchedCashPositionAdjustmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == BatchedCashPositionAdjustmentStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == BatchedCashPositionAdjustmentStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == BatchedCashPositionAdjustmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(BatchedCashPositionAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched cash position adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedValue() {
        return Math.round(minimum * (double) priority * 100.0) / 100.0;
    }

    public BatchedCashPositionAdjustment copy() {
        return new BatchedCashPositionAdjustment(
                code,
                label,
                source,
                minimum,
                visible,
                phone,
                priority,
                checksum,
                createdAt,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
