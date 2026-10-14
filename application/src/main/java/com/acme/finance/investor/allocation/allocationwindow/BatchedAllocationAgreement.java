package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.text.Text;

/** A batched allocation agreement. Its code is unique within a tenant. */
public final class BatchedAllocationAgreement {
    private final String code;
    private final String label;
    private final int sequence;
    private final int durationMinutes;
    private final int capacity;
    private final String segment;
    private BatchedAllocationAgreementStatus status;

    public BatchedAllocationAgreement(
            String code,
            String label,
            int sequence,
            int durationMinutes,
            int capacity,
            String segment,
            BatchedAllocationAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.sequence = sequence;
        this.durationMinutes = durationMinutes;
        this.capacity = capacity;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getSequence() {
        return sequence;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getSegment() {
        return segment;
    }

    public BatchedAllocationAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedAllocationAgreementStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedAllocationAgreementStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == BatchedAllocationAgreementStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == BatchedAllocationAgreementStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(BatchedAllocationAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched allocation agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netLoad() {
        return Math.round(((double) durationMinutes - (double) capacity) * 100.0) / 100.0;
    }

    public BatchedAllocationAgreement copy() {
        return new BatchedAllocationAgreement(code, label, sequence, durationMinutes, capacity, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
