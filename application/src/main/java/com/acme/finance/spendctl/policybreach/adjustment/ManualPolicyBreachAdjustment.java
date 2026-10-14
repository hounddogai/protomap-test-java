package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.text.Text;

/** One manual policy breach adjustment, with what the planners need to act on it. */
public final class ManualPolicyBreachAdjustment {
    private final String code;
    private final String label;
    private final double fxRate;
    private final String segment;
    private final String timezone;
    private final String entityCode;
    private ManualPolicyBreachAdjustmentStatus status;

    public ManualPolicyBreachAdjustment(
            String code,
            String label,
            double fxRate,
            String segment,
            String timezone,
            String entityCode,
            ManualPolicyBreachAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.segment = segment;
        this.timezone = timezone;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getSegment() {
        return segment;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public ManualPolicyBreachAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPolicyBreachAdjustmentStatus status) {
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

    public boolean canMoveTo(ManualPolicyBreachAdjustmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ManualPolicyBreachAdjustmentStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualPolicyBreachAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual policy breach adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "manual policy breach adjustment", code);
    }

    public double measuredValue() {
        return fxRate;
    }

    public ManualPolicyBreachAdjustment copy() {
        return new ManualPolicyBreachAdjustment(code, label, fxRate, segment, timezone, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
