package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.kit.text.Text;

/** A approval chain profile. Its code is unique within a tenant. */
public final class ApprovalChainProfile {
    private final String code;
    private final String name;
    private final String segment;
    private final String category;
    private final String externalRef;
    private final int batchSize;
    private final double weight;
    private final String source;
    private final int bookingDate;
    private ApprovalChainProfileStatus status;

    public ApprovalChainProfile(
            String code,
            String name,
            String segment,
            String category,
            String externalRef,
            int batchSize,
            double weight,
            String source,
            int bookingDate,
            ApprovalChainProfileStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.category = category;
        this.externalRef = externalRef;
        this.batchSize = batchSize;
        this.weight = weight;
        this.source = source;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public String getCategory() {
        return category;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getWeight() {
        return weight;
    }

    public String getSource() {
        return source;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public ApprovalChainProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainProfileStatus status) {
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

    public boolean canMoveTo(ApprovalChainProfileStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ApprovalChainProfileStatus.ACTIVE || next == ApprovalChainProfileStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == ApprovalChainProfileStatus.CLOSED;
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

    public void moveTo(ApprovalChainProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedVolume() {
        return Math.round((double) batchSize * weight * 100.0) / 100.0;
    }

    public ApprovalChainProfile copy() {
        return new ApprovalChainProfile(
                code,
                name,
                segment,
                category,
                externalRef,
                batchSize,
                weight,
                source,
                bookingDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
