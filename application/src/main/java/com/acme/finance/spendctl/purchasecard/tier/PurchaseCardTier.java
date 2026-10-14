package com.acme.finance.spendctl.purchasecard.tier;

import com.acme.finance.kit.text.Text;

/** One purchase card tier, with what the planners need to act on it. */
public final class PurchaseCardTier {
    private final String code;
    private String title;
    private final double margin;
    private final int bookingDate;
    private final int quantity;
    private double approvalLimit;
    private final String reviewer;
    private final double discount;
    private final double floorValue;
    private final double ratio;
    private final String checksum;
    private PurchaseCardTierStatus status;

    public PurchaseCardTier(
            String code,
            String title,
            double margin,
            int bookingDate,
            int quantity,
            double approvalLimit,
            String reviewer,
            double discount,
            double floorValue,
            double ratio,
            String checksum,
            PurchaseCardTierStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.bookingDate = bookingDate;
        this.quantity = quantity;
        this.approvalLimit = approvalLimit;
        this.reviewer = reviewer;
        this.discount = discount;
        this.floorValue = floorValue;
        this.ratio = ratio;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getMargin() {
        return margin;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getDiscount() {
        return discount;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getRatio() {
        return ratio;
    }

    public String getChecksum() {
        return checksum;
    }

    public PurchaseCardTierStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardTierStatus status) {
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

    public boolean canMoveTo(PurchaseCardTierStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PurchaseCardTierStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netExposure() {
        return Math.round((ratio - floorValue) * 100.0) / 100.0;
    }

    public PurchaseCardTier copy() {
        return new PurchaseCardTier(
                code,
                title,
                margin,
                bookingDate,
                quantity,
                approvalLimit,
                reviewer,
                discount,
                floorValue,
                ratio,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
