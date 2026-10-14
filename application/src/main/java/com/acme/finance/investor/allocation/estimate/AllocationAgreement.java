package com.acme.finance.investor.allocation.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a allocation agreement and its current status. */
public final class AllocationAgreement {
    private final String code;
    private final String label;
    private final int batchSize;
    private String unit;
    private String counterparty;
    private final double discount;
    private int priority;
    private final String segment;
    private final String checksum;
    private int createdAt;
    private AllocationAgreementStatus status;

    public AllocationAgreement(
            String code,
            String label,
            int batchSize,
            String unit,
            String counterparty,
            double discount,
            int priority,
            String segment,
            String checksum,
            int createdAt,
            AllocationAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.unit = unit;
        this.counterparty = counterparty;
        this.discount = discount;
        this.priority = priority;
        this.segment = segment;
        this.checksum = checksum;
        this.createdAt = createdAt;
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

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getDiscount() {
        return discount;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public String getSegment() {
        return segment;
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

    public AllocationAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationAgreementStatus status) {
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

    public boolean canMoveTo(AllocationAgreementStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AllocationAgreementStatus.DRAINING || next == AllocationAgreementStatus.STOPPED;
            }
            case WARMING -> {
                return next == AllocationAgreementStatus.STOPPED;
            }
            case READY -> {
                return next == AllocationAgreementStatus.DRAINING || next == AllocationAgreementStatus.STOPPED;
            }
            case DRAINING -> {
                return next == AllocationAgreementStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AllocationAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedValue() {
        return Math.round((double) priority * (double) createdAt * 100.0) / 100.0;
    }

    public AllocationAgreement copy() {
        return new AllocationAgreement(
                code,
                label,
                batchSize,
                unit,
                counterparty,
                discount,
                priority,
                segment,
                checksum,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
