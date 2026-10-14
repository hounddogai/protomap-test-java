package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.text.Text;

/** One covenant mapping, with what the planners need to act on it. */
public final class CovenantMapping {
    private final String code;
    private final String title;
    private final boolean visible;
    private final String externalRef;
    private final String reviewer;
    private final double weight;
    private final double floorValue;
    private CovenantMappingStatus status;

    public CovenantMapping(
            String code,
            String title,
            boolean visible,
            String externalRef,
            String reviewer,
            double weight,
            double floorValue,
            CovenantMappingStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.externalRef = externalRef;
        this.reviewer = reviewer;
        this.weight = weight;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getWeight() {
        return weight;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public CovenantMappingStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CovenantMappingStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == CovenantMappingStatus.DONE || next == CovenantMappingStatus.FAILED;
            }
            case DONE -> {
                return next == CovenantMappingStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CovenantMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedValue() {
        return Math.round((weight - floorValue) * 100.0) / 100.0;
    }

    public CovenantMapping copy() {
        return new CovenantMapping(code, title, visible, externalRef, reviewer, weight, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
