package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.text.Text;

/** A limit breach milestone. Its code is unique within a tenant. */
public final class LimitBreachMilestone {
    private String code;
    private String label;
    private final String entityCode;
    private final double floorValue;
    private final double budget;
    private int version;
    private final String checksum;
    private final int capacity;
    private final String currency;
    private LimitBreachMilestoneStatus status;

    public LimitBreachMilestone(
            String code,
            String label,
            String entityCode,
            double floorValue,
            double budget,
            int version,
            String checksum,
            int capacity,
            String currency,
            LimitBreachMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.floorValue = floorValue;
        this.budget = budget;
        this.version = version;
        this.checksum = checksum;
        this.capacity = capacity;
        this.currency = currency;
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

    public String getEntityCode() {
        return entityCode;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getBudget() {
        return budget;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getCurrency() {
        return currency;
    }

    public LimitBreachMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachMilestoneStatus status) {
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

    public boolean canMoveTo(LimitBreachMilestoneStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == LimitBreachMilestoneStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netVolume() {
        return Math.round((floorValue - (double) version) * 100.0) / 100.0;
    }

    public LimitBreachMilestone copy() {
        return new LimitBreachMilestone(
                code,
                label,
                entityCode,
                floorValue,
                budget,
                version,
                checksum,
                capacity,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
