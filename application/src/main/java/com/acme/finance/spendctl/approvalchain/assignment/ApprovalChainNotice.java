package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.text.Text;

/** A approval chain notice. Its code is unique within a tenant. */
public final class ApprovalChainNotice {
    private String code;
    private String name;
    private final double discount;
    private String notes;
    private String segment;
    private final int capacity;
    private final String entityCode;
    private final int limit;
    private final double budget;
    private final double exposure;
    private ApprovalChainNoticeStatus status;

    public ApprovalChainNotice(
            String code,
            String name,
            double discount,
            String notes,
            String segment,
            int capacity,
            String entityCode,
            int limit,
            double budget,
            double exposure,
            ApprovalChainNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.notes = notes;
        this.segment = segment;
        this.capacity = capacity;
        this.entityCode = entityCode;
        this.limit = limit;
        this.budget = budget;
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

    public double getDiscount() {
        return discount;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getLimit() {
        return limit;
    }

    public double getBudget() {
        return budget;
    }

    public double getExposure() {
        return exposure;
    }

    public ApprovalChainNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainNoticeStatus status) {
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

    public boolean canMoveTo(ApprovalChainNoticeStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ApprovalChainNoticeStatus.PENDING || next == ApprovalChainNoticeStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedValue() {
        return Math.round(((double) limit - (double) capacity) * 100.0) / 100.0;
    }

    public ApprovalChainNotice copy() {
        return new ApprovalChainNotice(
                code,
                name,
                discount,
                notes,
                segment,
                capacity,
                entityCode,
                limit,
                budget,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
