package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a tiered exposure allocation and its current status. */
public final class TieredExposureAllocation {
    private String code;
    private final String name;
    private final double approvalLimit;
    private int sequence;
    private final double weight;
    private String segment;
    private final boolean active;
    private double ceiling;
    private TieredExposureAllocationStatus status;

    public TieredExposureAllocation(
            String code,
            String name,
            double approvalLimit,
            int sequence,
            double weight,
            String segment,
            boolean active,
            double ceiling,
            TieredExposureAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.sequence = sequence;
        this.weight = weight;
        this.segment = segment;
        this.active = active;
        this.ceiling = ceiling;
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

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public double getWeight() {
        return weight;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public boolean isActive() {
        return active;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public TieredExposureAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(TieredExposureAllocationStatus status) {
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

    public boolean canMoveTo(TieredExposureAllocationStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == TieredExposureAllocationStatus.REVOKED || next == TieredExposureAllocationStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == TieredExposureAllocationStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TieredExposureAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered exposure allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tiered exposure allocation", code);
    }

    public double netVolume() {
        return Math.round(((double) sequence - weight) * 100.0) / 100.0;
    }

    public TieredExposureAllocation copy() {
        return new TieredExposureAllocation(
                code,
                name,
                approvalLimit,
                sequence,
                weight,
                segment,
                active,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
