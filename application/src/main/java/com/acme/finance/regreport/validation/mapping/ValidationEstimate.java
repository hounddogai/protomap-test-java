package com.acme.finance.regreport.validation.mapping;

import com.acme.finance.kit.text.Text;

/** A validation estimate as the validation team keeps it. */
public final class ValidationEstimate {
    private final String code;
    private final String name;
    private final boolean pinned;
    private final double taxRate;
    private final boolean approved;
    private final double exposure;
    private ValidationEstimateStatus status;

    public ValidationEstimate(
            String code,
            String name,
            boolean pinned,
            double taxRate,
            boolean approved,
            double exposure,
            ValidationEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.taxRate = taxRate;
        this.approved = approved;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getExposure() {
        return exposure;
    }

    public ValidationEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationEstimateStatus status) {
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

    public boolean canMoveTo(ValidationEstimateStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ValidationEstimateStatus.REJECTED || next == ValidationEstimateStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == ValidationEstimateStatus.REJECTED || next == ValidationEstimateStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ValidationEstimateStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ValidationEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "validation estimate", code);
    }

    public double weightedTotal() {
        return Math.round(exposure * taxRate * 100.0) / 100.0;
    }

    public ValidationEstimate copy() {
        return new ValidationEstimate(code, name, pinned, taxRate, approved, exposure, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
