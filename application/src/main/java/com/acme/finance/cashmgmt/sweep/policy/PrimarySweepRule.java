package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.text.Text;

/** A primary sweep rule. Its code is unique within a tenant. */
public final class PrimarySweepRule {
    private String code;
    private final String name;
    private String description;
    private String source;
    private final double exposure;
    private double floorValue;
    private final double approvalLimit;
    private PrimarySweepRuleStatus status;

    public PrimarySweepRule(
            String code,
            String name,
            String description,
            String source,
            double exposure,
            double floorValue,
            double approvalLimit,
            PrimarySweepRuleStatus status) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.source = source;
        this.exposure = exposure;
        this.floorValue = floorValue;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getExposure() {
        return exposure;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public PrimarySweepRuleStatus getStatus() {
        return status;
    }

    public void setStatus(PrimarySweepRuleStatus status) {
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

    public boolean canMoveTo(PrimarySweepRuleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PrimarySweepRuleStatus.REVOKED || next == PrimarySweepRuleStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == PrimarySweepRuleStatus.REVOKED || next == PrimarySweepRuleStatus.EXPIRED;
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

    public void moveTo(PrimarySweepRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary sweep rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveValue() {
        return Math.round((approvalLimit - exposure) * 100.0) / 100.0;
    }

    public PrimarySweepRule copy() {
        return new PrimarySweepRule(code, name, description, source, exposure, floorValue, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
