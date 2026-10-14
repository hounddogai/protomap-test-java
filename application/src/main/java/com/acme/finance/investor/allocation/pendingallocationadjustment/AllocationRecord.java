package com.acme.finance.investor.allocation.pendingallocationadjustment;

import com.acme.finance.kit.text.Text;

/** The record of a allocation record and its current status. */
public final class AllocationRecord {
    private final String code;
    private final String label;
    private final String name;
    private final String category;
    private final boolean pinned;
    private final boolean visible;
    private final String country;
    private int createdAt;
    private final double discount;
    private final double floorValue;
    private AllocationRecordStatus status;

    public AllocationRecord(
            String code,
            String label,
            String name,
            String category,
            boolean pinned,
            boolean visible,
            String country,
            int createdAt,
            double discount,
            double floorValue,
            AllocationRecordStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.category = category;
        this.pinned = pinned;
        this.visible = visible;
        this.country = country;
        this.createdAt = createdAt;
        this.discount = discount;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public boolean isPinned() {
        return pinned;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCountry() {
        return country;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getDiscount() {
        return discount;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public AllocationRecordStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationRecordStatus status) {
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

    public boolean canMoveTo(AllocationRecordStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == AllocationRecordStatus.RESOLVED || next == AllocationRecordStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == AllocationRecordStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AllocationRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedExposure() {
        return Math.round((discount + (double) createdAt) * 100.0) / 100.0;
    }

    public AllocationRecord copy() {
        return new AllocationRecord(
                code,
                label,
                name,
                category,
                pinned,
                visible,
                country,
                createdAt,
                discount,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
