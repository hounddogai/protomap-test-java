package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.text.Text;

/** The record of a headcount plan bundle and its current status. */
public final class HeadcountPlanBundle {
    private final String code;
    private final String name;
    private final int capacity;
    private final String checksum;
    private final double ratio;
    private final double exposure;
    private int createdAt;
    private final boolean visible;
    private final int quantity;
    private final double margin;
    private final String contactEmail;
    private HeadcountPlanBundleStatus status;

    public HeadcountPlanBundle(
            String code,
            String name,
            int capacity,
            String checksum,
            double ratio,
            double exposure,
            int createdAt,
            boolean visible,
            int quantity,
            double margin,
            String contactEmail,
            HeadcountPlanBundleStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.checksum = checksum;
        this.ratio = ratio;
        this.exposure = exposure;
        this.createdAt = createdAt;
        this.visible = visible;
        this.quantity = quantity;
        this.margin = margin;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getRatio() {
        return ratio;
    }

    public double getExposure() {
        return exposure;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getMargin() {
        return margin;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public HeadcountPlanBundleStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanBundleStatus status) {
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

    public boolean canMoveTo(HeadcountPlanBundleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == HeadcountPlanBundleStatus.IN_PROGRESS || next == HeadcountPlanBundleStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == HeadcountPlanBundleStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == HeadcountPlanBundleStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == HeadcountPlanBundleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedExposure() {
        return Math.round(((double) capacity - ratio) * 100.0) / 100.0;
    }

    public HeadcountPlanBundle copy() {
        return new HeadcountPlanBundle(
                code,
                name,
                capacity,
                checksum,
                ratio,
                exposure,
                createdAt,
                visible,
                quantity,
                margin,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
