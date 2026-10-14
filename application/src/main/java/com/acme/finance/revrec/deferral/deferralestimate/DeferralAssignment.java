package com.acme.finance.revrec.deferral.deferralestimate;

import com.acme.finance.kit.text.Text;

/** One deferral assignment, with what the planners need to act on it. */
public final class DeferralAssignment {
    private final String code;
    private final String label;
    private final String description;
    private final String name;
    private final int retries;
    private final double discount;
    private final String unit;
    private DeferralAssignmentStatus status;

    public DeferralAssignment(
            String code,
            String label,
            String description,
            String name,
            int retries,
            double discount,
            String unit,
            DeferralAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.name = name;
        this.retries = retries;
        this.discount = discount;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public double getDiscount() {
        return discount;
    }

    public String getUnit() {
        return unit;
    }

    public DeferralAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralAssignmentStatus status) {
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

    public boolean canMoveTo(DeferralAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == DeferralAssignmentStatus.DONE || next == DeferralAssignmentStatus.FAILED;
            }
            case DONE -> {
                return next == DeferralAssignmentStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(DeferralAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedLoad() {
        return Math.round(discount * (double) retries * 100.0) / 100.0;
    }

    public DeferralAssignment copy() {
        return new DeferralAssignment(code, label, description, name, retries, discount, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
