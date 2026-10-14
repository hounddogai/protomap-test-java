package com.acme.finance.spendctl.purchasecard.budget;

import com.acme.finance.kit.text.Text;

/** One purchase card group, with what the planners need to act on it. */
public final class PurchaseCardGroup {
    private final String code;
    private final String title;
    private String phone;
    private String costCenter;
    private final String notes;
    private double floorValue;
    private int revision;
    private final double discount;
    private final double amount;
    private PurchaseCardGroupStatus status;

    public PurchaseCardGroup(
            String code,
            String title,
            String phone,
            String costCenter,
            String notes,
            double floorValue,
            int revision,
            double discount,
            double amount,
            PurchaseCardGroupStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.costCenter = costCenter;
        this.notes = notes;
        this.floorValue = floorValue;
        this.revision = revision;
        this.discount = discount;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getNotes() {
        return notes;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getDiscount() {
        return discount;
    }

    public double getAmount() {
        return amount;
    }

    public PurchaseCardGroupStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardGroupStatus status) {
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

    public boolean canMoveTo(PurchaseCardGroupStatus next) {
        switch (status) {
            case CREATED -> {
                return next == PurchaseCardGroupStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == PurchaseCardGroupStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "purchase card group", code);
    }

    public double effectiveExposure() {
        return Math.round((floorValue - discount) * 100.0) / 100.0;
    }

    public PurchaseCardGroup copy() {
        return new PurchaseCardGroup(
                code,
                title,
                phone,
                costCenter,
                notes,
                floorValue,
                revision,
                discount,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
