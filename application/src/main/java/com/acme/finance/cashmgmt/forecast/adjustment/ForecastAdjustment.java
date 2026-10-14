package com.acme.finance.cashmgmt.forecast.adjustment;

import com.acme.finance.kit.text.Text;

/** One forecast adjustment, with what the planners need to act on it. */
public final class ForecastAdjustment {
    private final String code;
    private final String label;
    private final String externalRef;
    private int sequence;
    private final int windowDays;
    private double approvalLimit;
    private final double interestRate;
    private final int tenorDays;
    private String ownerId;
    private final String entityCode;
    private ForecastAdjustmentStatus status;

    public ForecastAdjustment(
            String code,
            String label,
            String externalRef,
            int sequence,
            int windowDays,
            double approvalLimit,
            double interestRate,
            int tenorDays,
            String ownerId,
            String entityCode,
            ForecastAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.sequence = sequence;
        this.windowDays = windowDays;
        this.approvalLimit = approvalLimit;
        this.interestRate = interestRate;
        this.tenorDays = tenorDays;
        this.ownerId = ownerId;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public ForecastAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(ForecastAdjustmentStatus status) {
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

    public boolean canMoveTo(ForecastAdjustmentStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ForecastAdjustmentStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ForecastAdjustmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ForecastAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("forecast adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netVolume() {
        return Math.round(((double) tenorDays + (double) windowDays) * 100.0) / 100.0;
    }

    public ForecastAdjustment copy() {
        return new ForecastAdjustment(
                code,
                label,
                externalRef,
                sequence,
                windowDays,
                approvalLimit,
                interestRate,
                tenorDays,
                ownerId,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
