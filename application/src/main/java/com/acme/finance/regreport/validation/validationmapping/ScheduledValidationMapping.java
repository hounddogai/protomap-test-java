package com.acme.finance.regreport.validation.validationmapping;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled validation mapping and its current status. */
public final class ScheduledValidationMapping {
    private String code;
    private final String label;
    private int valueDate;
    private int graceDays;
    private final double approvalLimit;
    private ScheduledValidationMappingStatus status;

    public ScheduledValidationMapping(
            String code,
            String label,
            int valueDate,
            int graceDays,
            double approvalLimit,
            ScheduledValidationMappingStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.graceDays = graceDays;
        this.approvalLimit = approvalLimit;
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

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public ScheduledValidationMappingStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledValidationMappingStatus status) {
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

    public boolean canMoveTo(ScheduledValidationMappingStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ScheduledValidationMappingStatus.GRANTED;
            }
            case GRANTED -> {
                return next == ScheduledValidationMappingStatus.REVOKED || next == ScheduledValidationMappingStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ScheduledValidationMappingStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledValidationMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled validation mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled validation mapping", code);
    }

    public double projectedLoad() {
        return Math.round((approvalLimit + (double) graceDays) * 100.0) / 100.0;
    }

    public ScheduledValidationMapping copy() {
        return new ScheduledValidationMapping(code, label, valueDate, graceDays, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
