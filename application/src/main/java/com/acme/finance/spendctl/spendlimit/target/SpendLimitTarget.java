package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.text.Text;

/** The record of a spend limit target and its current status. */
public final class SpendLimitTarget {
    private final String code;
    private String label;
    private double floorValue;
    private final int limit;
    private final int sequence;
    private String name;
    private final String description;
    private SpendLimitTargetStatus status;

    public SpendLimitTarget(
            String code,
            String label,
            double floorValue,
            int limit,
            int sequence,
            String name,
            String description,
            SpendLimitTargetStatus status) {
        this.code = code;
        this.label = label;
        this.floorValue = floorValue;
        this.limit = limit;
        this.sequence = sequence;
        this.name = name;
        this.description = description;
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

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public int getLimit() {
        return limit;
    }

    public int getSequence() {
        return sequence;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public SpendLimitTargetStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitTargetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SpendLimitTargetStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == SpendLimitTargetStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedExposure() {
        return Math.round((floorValue - (double) limit) * 100.0) / 100.0;
    }

    public SpendLimitTarget copy() {
        return new SpendLimitTarget(code, label, floorValue, limit, sequence, name, description, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
