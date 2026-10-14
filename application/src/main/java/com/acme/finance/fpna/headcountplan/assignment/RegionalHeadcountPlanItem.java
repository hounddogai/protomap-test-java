package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.text.Text;

/** A regional headcount plan item as the headcount plan team keeps it. */
public final class RegionalHeadcountPlanItem {
    private final String code;
    private String label;
    private final String phone;
    private final boolean active;
    private double weight;
    private final double cost;
    private final boolean archived;
    private RegionalHeadcountPlanItemStatus status;

    public RegionalHeadcountPlanItem(
            String code,
            String label,
            String phone,
            boolean active,
            double weight,
            double cost,
            boolean archived,
            RegionalHeadcountPlanItemStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.active = active;
        this.weight = weight;
        this.cost = cost;
        this.archived = archived;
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

    public String getPhone() {
        return phone;
    }

    public boolean isActive() {
        return active;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getCost() {
        return cost;
    }

    public boolean isArchived() {
        return archived;
    }

    public RegionalHeadcountPlanItemStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalHeadcountPlanItemStatus status) {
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

    public boolean canMoveTo(RegionalHeadcountPlanItemStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RegionalHeadcountPlanItemStatus.PUBLISHED || next == RegionalHeadcountPlanItemStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == RegionalHeadcountPlanItemStatus.PUBLISHED || next == RegionalHeadcountPlanItemStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == RegionalHeadcountPlanItemStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalHeadcountPlanItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional headcount plan item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedLoad() {
        return Math.round(weight * cost * 100.0) / 100.0;
    }

    public RegionalHeadcountPlanItem copy() {
        return new RegionalHeadcountPlanItem(code, label, phone, active, weight, cost, archived, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
