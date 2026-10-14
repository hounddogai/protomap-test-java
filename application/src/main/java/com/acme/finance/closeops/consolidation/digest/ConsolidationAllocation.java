package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.text.Text;

/** The record of a consolidation allocation and its current status. */
public final class ConsolidationAllocation {
    private String code;
    private String title;
    private String costCenter;
    private int sequence;
    private final int valueDate;
    private ConsolidationAllocationStatus status;

    public ConsolidationAllocation(
            String code,
            String title,
            String costCenter,
            int sequence,
            int valueDate,
            ConsolidationAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.sequence = sequence;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getValueDate() {
        return valueDate;
    }

    public ConsolidationAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationAllocationStatus status) {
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

    public boolean canMoveTo(ConsolidationAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ConsolidationAllocationStatus.PUBLISHED || next == ConsolidationAllocationStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == ConsolidationAllocationStatus.PUBLISHED || next == ConsolidationAllocationStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == ConsolidationAllocationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveTotal() {
        return Math.round((double) sequence * (double) valueDate * 100.0) / 100.0;
    }

    public ConsolidationAllocation copy() {
        return new ConsolidationAllocation(code, title, costCenter, sequence, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
