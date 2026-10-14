package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.text.Text;

/** The record of a consolidation milestone and its current status. */
public final class ConsolidationMilestone {
    private final String code;
    private final String label;
    private final double cost;
    private final double floorValue;
    private final int quantity;
    private final String timezone;
    private final int valueDate;
    private ConsolidationMilestoneStatus status;

    public ConsolidationMilestone(
            String code,
            String label,
            double cost,
            double floorValue,
            int quantity,
            String timezone,
            int valueDate,
            ConsolidationMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.floorValue = floorValue;
        this.quantity = quantity;
        this.timezone = timezone;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getCost() {
        return cost;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getValueDate() {
        return valueDate;
    }

    public ConsolidationMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ConsolidationMilestoneStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ConsolidationMilestoneStatus.STOPPED;
            }
            case WARMING -> {
                return next == ConsolidationMilestoneStatus.DRAINING;
            }
            case READY -> {
                return next == ConsolidationMilestoneStatus.DRAINING;
            }
            case DRAINING -> {
                return next == ConsolidationMilestoneStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedLoad() {
        return Math.round((floorValue + (double) quantity) * 100.0) / 100.0;
    }

    public ConsolidationMilestone copy() {
        return new ConsolidationMilestone(code, label, cost, floorValue, quantity, timezone, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
