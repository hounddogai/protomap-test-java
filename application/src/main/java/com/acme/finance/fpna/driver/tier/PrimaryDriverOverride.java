package com.acme.finance.fpna.driver.tier;

import com.acme.finance.kit.text.Text;

/** A primary driver override. Its code is unique within a tenant. */
public final class PrimaryDriverOverride {
    private final String code;
    private final String label;
    private String entityCode;
    private final double threshold;
    private final double approvalLimit;
    private final double exposure;
    private double maximum;
    private final double ceiling;
    private PrimaryDriverOverrideStatus status;

    public PrimaryDriverOverride(
            String code,
            String label,
            String entityCode,
            double threshold,
            double approvalLimit,
            double exposure,
            double maximum,
            double ceiling,
            PrimaryDriverOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.threshold = threshold;
        this.approvalLimit = approvalLimit;
        this.exposure = exposure;
        this.maximum = maximum;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getExposure() {
        return exposure;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public PrimaryDriverOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryDriverOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryDriverOverrideStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == PrimaryDriverOverrideStatus.IN_PROGRESS || next == PrimaryDriverOverrideStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == PrimaryDriverOverrideStatus.COMPLETED || next == PrimaryDriverOverrideStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == PrimaryDriverOverrideStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryDriverOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary driver override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedTotal() {
        return Math.round((exposure + maximum) * 100.0) / 100.0;
    }

    public PrimaryDriverOverride copy() {
        return new PrimaryDriverOverride(
                code,
                label,
                entityCode,
                threshold,
                approvalLimit,
                exposure,
                maximum,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
