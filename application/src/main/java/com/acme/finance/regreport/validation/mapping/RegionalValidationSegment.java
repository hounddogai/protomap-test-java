package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.text.Text;

/** One regional validation segment, with what the planners need to act on it. */
public final class RegionalValidationSegment {
    private final String code;
    private String name;
    private String reviewer;
    private final String description;
    private final double fxRate;
    private final double cost;
    private final String ownerId;
    private final String unit;
    private RegionalValidationSegmentStatus status;

    public RegionalValidationSegment(
            String code,
            String name,
            String reviewer,
            String description,
            double fxRate,
            double cost,
            String ownerId,
            String unit,
            RegionalValidationSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.description = description;
        this.fxRate = fxRate;
        this.cost = cost;
        this.ownerId = ownerId;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getDescription() {
        return description;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getCost() {
        return cost;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getUnit() {
        return unit;
    }

    public RegionalValidationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalValidationSegmentStatus status) {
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

    public boolean canMoveTo(RegionalValidationSegmentStatus next) {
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
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RegionalValidationSegmentStatus.SUSPENDED || next == RegionalValidationSegmentStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalValidationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional validation segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double projectedExposure() {
        return Math.round((fxRate + cost) * 100.0) / 100.0;
    }

    public RegionalValidationSegment copy() {
        return new RegionalValidationSegment(code, name, reviewer, description, fxRate, cost, ownerId, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
