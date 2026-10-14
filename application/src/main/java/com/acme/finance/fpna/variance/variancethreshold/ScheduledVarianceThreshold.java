package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled variance threshold and its current status. */
public final class ScheduledVarianceThreshold {
    private final String code;
    private String label;
    private double maximum;
    private String entityCode;
    private String description;
    private ScheduledVarianceThresholdStatus status;

    public ScheduledVarianceThreshold(
            String code,
            String label,
            double maximum,
            String entityCode,
            String description,
            ScheduledVarianceThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.entityCode = entityCode;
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

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public ScheduledVarianceThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledVarianceThresholdStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledVarianceThresholdStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ScheduledVarianceThresholdStatus.READY || next == ScheduledVarianceThresholdStatus.DRAINING;
            }
            case READY -> {
                return next == ScheduledVarianceThresholdStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ScheduledVarianceThresholdStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledVarianceThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled variance threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return maximum;
    }

    public ScheduledVarianceThreshold copy() {
        return new ScheduledVarianceThreshold(code, label, maximum, entityCode, description, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
