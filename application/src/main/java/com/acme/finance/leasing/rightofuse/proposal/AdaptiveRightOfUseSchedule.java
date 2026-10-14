package com.acme.finance.leasing.rightofuse.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive right of use schedule and its current status. */
public final class AdaptiveRightOfUseSchedule {
    private final String code;
    private final String name;
    private final double weight;
    private final int attempts;
    private final String notes;
    private final boolean approved;
    private final String counterparty;
    private final String fiscalPeriod;
    private final double threshold;
    private final String invoiceRef;
    private final String unit;
    private AdaptiveRightOfUseScheduleStatus status;

    public AdaptiveRightOfUseSchedule(
            String code,
            String name,
            double weight,
            int attempts,
            String notes,
            boolean approved,
            String counterparty,
            String fiscalPeriod,
            double threshold,
            String invoiceRef,
            String unit,
            AdaptiveRightOfUseScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.attempts = attempts;
        this.notes = notes;
        this.approved = approved;
        this.counterparty = counterparty;
        this.fiscalPeriod = fiscalPeriod;
        this.threshold = threshold;
        this.invoiceRef = invoiceRef;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getNotes() {
        return notes;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getUnit() {
        return unit;
    }

    public AdaptiveRightOfUseScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveRightOfUseScheduleStatus status) {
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

    public boolean canMoveTo(AdaptiveRightOfUseScheduleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == AdaptiveRightOfUseScheduleStatus.ACTIVE || next == AdaptiveRightOfUseScheduleStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == AdaptiveRightOfUseScheduleStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == AdaptiveRightOfUseScheduleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveRightOfUseScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive right of use schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netLoad() {
        return Math.round(((double) attempts + weight) * 100.0) / 100.0;
    }

    public AdaptiveRightOfUseSchedule copy() {
        return new AdaptiveRightOfUseSchedule(
                code,
                name,
                weight,
                attempts,
                notes,
                approved,
                counterparty,
                fiscalPeriod,
                threshold,
                invoiceRef,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
