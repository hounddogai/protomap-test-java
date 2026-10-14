package com.acme.finance.leasing.rightofuse.mapping;

import com.acme.finance.kit.text.Text;

/** The record of a regional right of use mapping and its current status. */
public final class RegionalRightOfUseMapping {
    private String code;
    private String label;
    private final double maximum;
    private double budget;
    private final double ratio;
    private RegionalRightOfUseMappingStatus status;

    public RegionalRightOfUseMapping(
            String code,
            String label,
            double maximum,
            double budget,
            double ratio,
            RegionalRightOfUseMappingStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.budget = budget;
        this.ratio = ratio;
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

    public double getMaximum() {
        return maximum;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public double getRatio() {
        return ratio;
    }

    public RegionalRightOfUseMappingStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalRightOfUseMappingStatus status) {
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

    public boolean canMoveTo(RegionalRightOfUseMappingStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RegionalRightOfUseMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional right of use mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedLoad() {
        return Math.round((maximum - budget) * 100.0) / 100.0;
    }

    public RegionalRightOfUseMapping copy() {
        return new RegionalRightOfUseMapping(code, label, maximum, budget, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
