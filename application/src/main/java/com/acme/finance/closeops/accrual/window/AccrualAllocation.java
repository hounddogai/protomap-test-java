package com.acme.finance.closeops.accrual.window;

import com.acme.finance.kit.text.Text;

/** A accrual allocation. Its code is unique within a tenant. */
public final class AccrualAllocation {
    private String code;
    private final String label;
    private int sequence;
    private int batchSize;
    private int updatedAt;
    private final boolean approved;
    private String segment;
    private final String source;
    private final String currency;
    private final double maximum;
    private final String reviewer;
    private AccrualAllocationStatus status;

    public AccrualAllocation(
            String code,
            String label,
            int sequence,
            int batchSize,
            int updatedAt,
            boolean approved,
            String segment,
            String source,
            String currency,
            double maximum,
            String reviewer,
            AccrualAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.batchSize = batchSize;
        this.updatedAt = updatedAt;
        this.approved = approved;
        this.segment = segment;
        this.source = source;
        this.currency = currency;
        this.maximum = maximum;
        this.reviewer = reviewer;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public String getSource() {
        return source;
    }

    public String getCurrency() {
        return currency;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getReviewer() {
        return reviewer;
    }

    public AccrualAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AccrualAllocationStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == AccrualAllocationStatus.GRANTED || next == AccrualAllocationStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AccrualAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "accrual allocation", code);
    }

    public double projectedValue() {
        return Math.round((maximum + (double) updatedAt) * 100.0) / 100.0;
    }

    public AccrualAllocation copy() {
        return new AccrualAllocation(
                code,
                label,
                sequence,
                batchSize,
                updatedAt,
                approved,
                segment,
                source,
                currency,
                maximum,
                reviewer,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
