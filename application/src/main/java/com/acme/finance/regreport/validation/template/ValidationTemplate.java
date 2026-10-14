package com.acme.finance.regreport.validation.template;

import com.acme.finance.kit.text.Text;

/** A validation template as the validation team keeps it. */
public final class ValidationTemplate {
    private final String code;
    private final String name;
    private final boolean active;
    private final String channel;
    private final int capacity;
    private int createdAt;
    private final String checksum;
    private final double floorValue;
    private final int updatedAt;
    private final double discount;
    private final String region;
    private ValidationTemplateStatus status;

    public ValidationTemplate(
            String code,
            String name,
            boolean active,
            String channel,
            int capacity,
            int createdAt,
            String checksum,
            double floorValue,
            int updatedAt,
            double discount,
            String region,
            ValidationTemplateStatus status) {
        this.code = code;
        this.name = name;
        this.active = active;
        this.channel = channel;
        this.capacity = capacity;
        this.createdAt = createdAt;
        this.checksum = checksum;
        this.floorValue = floorValue;
        this.updatedAt = updatedAt;
        this.discount = discount;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public String getChannel() {
        return channel;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public double getDiscount() {
        return discount;
    }

    public String getRegion() {
        return region;
    }

    public ValidationTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationTemplateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationTemplateStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ValidationTemplateStatus.APPROVED;
            }
            case APPROVED -> {
                return next == ValidationTemplateStatus.REJECTED;
            }
            case REJECTED -> {
                return next == ValidationTemplateStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ValidationTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round((double) capacity * (double) createdAt * 100.0) / 100.0;
    }

    public ValidationTemplate copy() {
        return new ValidationTemplate(
                code,
                name,
                active,
                channel,
                capacity,
                createdAt,
                checksum,
                floorValue,
                updatedAt,
                discount,
                region,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
