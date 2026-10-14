package com.acme.finance.fpna.driver.cycle;

import com.acme.finance.kit.text.Text;

/** One driver cycle, with what the planners need to act on it. */
public final class DriverCycle {
    private final String code;
    private String label;
    private final boolean visible;
    private String category;
    private final int bookingDate;
    private int createdAt;
    private String entityCode;
    private final boolean approved;
    private final double floorValue;
    private DriverCycleStatus status;

    public DriverCycle(
            String code,
            String label,
            boolean visible,
            String category,
            int bookingDate,
            int createdAt,
            String entityCode,
            boolean approved,
            double floorValue,
            DriverCycleStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.category = category;
        this.bookingDate = bookingDate;
        this.createdAt = createdAt;
        this.entityCode = entityCode;
        this.approved = approved;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public DriverCycleStatus getStatus() {
        return status;
    }

    public void setStatus(DriverCycleStatus status) {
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

    public boolean canMoveTo(DriverCycleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == DriverCycleStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == DriverCycleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(DriverCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveTotal() {
        return Math.round((double) createdAt * floorValue * 100.0) / 100.0;
    }

    public DriverCycle copy() {
        return new DriverCycle(
                code,
                label,
                visible,
                category,
                bookingDate,
                createdAt,
                entityCode,
                approved,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
