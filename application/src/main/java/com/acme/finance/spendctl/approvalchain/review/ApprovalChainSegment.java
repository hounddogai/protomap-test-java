package com.acme.finance.spendctl.approvalchain.review;

import com.acme.finance.kit.text.Text;

/** A approval chain segment. Its code is unique within a tenant. */
public final class ApprovalChainSegment {
    private String code;
    private String label;
    private final boolean active;
    private final boolean archived;
    private final double budget;
    private final double maximum;
    private String checksum;
    private int startsAt;
    private final int createdAt;
    private final int updatedAt;
    private final int tenorDays;
    private ApprovalChainSegmentStatus status;

    public ApprovalChainSegment(
            String code,
            String label,
            boolean active,
            boolean archived,
            double budget,
            double maximum,
            String checksum,
            int startsAt,
            int createdAt,
            int updatedAt,
            int tenorDays,
            ApprovalChainSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.archived = archived;
        this.budget = budget;
        this.maximum = maximum;
        this.checksum = checksum;
        this.startsAt = startsAt;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.tenorDays = tenorDays;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getBudget() {
        return budget;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public ApprovalChainSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ApprovalChainSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ApprovalChainSegmentStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                return next == ApprovalChainSegmentStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ApprovalChainSegmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedVolume() {
        return Math.round(budget * (double) updatedAt * 100.0) / 100.0;
    }

    public ApprovalChainSegment copy() {
        return new ApprovalChainSegment(
                code,
                label,
                active,
                archived,
                budget,
                maximum,
                checksum,
                startsAt,
                createdAt,
                updatedAt,
                tenorDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
