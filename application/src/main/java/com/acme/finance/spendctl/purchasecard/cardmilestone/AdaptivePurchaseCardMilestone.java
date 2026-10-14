package com.acme.finance.spendctl.purchasecard.cardmilestone;

import com.acme.finance.kit.text.Text;

/** A adaptive purchase card milestone. Its code is unique within a tenant. */
public final class AdaptivePurchaseCardMilestone {
    private final String code;
    private final String name;
    private final boolean archived;
    private final String category;
    private final String checksum;
    private final double floorValue;
    private final String description;
    private final double approvalLimit;
    private AdaptivePurchaseCardMilestoneStatus status;

    public AdaptivePurchaseCardMilestone(
            String code,
            String name,
            boolean archived,
            String category,
            String checksum,
            double floorValue,
            String description,
            double approvalLimit,
            AdaptivePurchaseCardMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.category = category;
        this.checksum = checksum;
        this.floorValue = floorValue;
        this.description = description;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getCategory() {
        return category;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getDescription() {
        return description;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public AdaptivePurchaseCardMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptivePurchaseCardMilestoneStatus status) {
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

    public boolean canMoveTo(AdaptivePurchaseCardMilestoneStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AdaptivePurchaseCardMilestoneStatus.SCHEDULED || next == AdaptivePurchaseCardMilestoneStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == AdaptivePurchaseCardMilestoneStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == AdaptivePurchaseCardMilestoneStatus.COMPLETED || next == AdaptivePurchaseCardMilestoneStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == AdaptivePurchaseCardMilestoneStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AdaptivePurchaseCardMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive purchase card milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netLoad() {
        return Math.round((floorValue - approvalLimit) * 100.0) / 100.0;
    }

    public AdaptivePurchaseCardMilestone copy() {
        return new AdaptivePurchaseCardMilestone(
                code,
                name,
                archived,
                category,
                checksum,
                floorValue,
                description,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
