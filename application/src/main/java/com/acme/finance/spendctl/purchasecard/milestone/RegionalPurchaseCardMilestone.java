package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a regional purchase card milestone and its current status. */
public final class RegionalPurchaseCardMilestone {
    private String code;
    private String label;
    private final String ownerId;
    private final boolean approved;
    private String unit;
    private final String phone;
    private final String costCenter;
    private final String source;
    private final boolean visible;
    private final String contactEmail;
    private final double interestRate;
    private RegionalPurchaseCardMilestoneStatus status;

    public RegionalPurchaseCardMilestone(
            String code,
            String label,
            String ownerId,
            boolean approved,
            String unit,
            String phone,
            String costCenter,
            String source,
            boolean visible,
            String contactEmail,
            double interestRate,
            RegionalPurchaseCardMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.approved = approved;
        this.unit = unit;
        this.phone = phone;
        this.costCenter = costCenter;
        this.source = source;
        this.visible = visible;
        this.contactEmail = contactEmail;
        this.interestRate = interestRate;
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

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getPhone() {
        return phone;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getSource() {
        return source;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public RegionalPurchaseCardMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalPurchaseCardMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalPurchaseCardMilestoneStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RegionalPurchaseCardMilestoneStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RegionalPurchaseCardMilestoneStatus.REOPENED || next == RegionalPurchaseCardMilestoneStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == RegionalPurchaseCardMilestoneStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RegionalPurchaseCardMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional purchase card milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return interestRate;
    }

    public RegionalPurchaseCardMilestone copy() {
        return new RegionalPurchaseCardMilestone(
                code,
                label,
                ownerId,
                approved,
                unit,
                phone,
                costCenter,
                source,
                visible,
                contactEmail,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
