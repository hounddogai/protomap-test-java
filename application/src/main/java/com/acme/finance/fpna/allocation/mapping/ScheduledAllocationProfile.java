package com.acme.finance.fpna.allocation.mapping;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled allocation profile and its current status. */
public final class ScheduledAllocationProfile {
    private final String code;
    private final String label;
    private final String fiscalPeriod;
    private final String counterparty;
    private final double score;
    private final String currency;
    private final double floorValue;
    private final double approvalLimit;
    private ScheduledAllocationProfileStatus status;

    public ScheduledAllocationProfile(
            String code,
            String label,
            String fiscalPeriod,
            String counterparty,
            double score,
            String currency,
            double floorValue,
            double approvalLimit,
            ScheduledAllocationProfileStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.counterparty = counterparty;
        this.score = score;
        this.currency = currency;
        this.floorValue = floorValue;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getScore() {
        return score;
    }

    public String getCurrency() {
        return currency;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public ScheduledAllocationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledAllocationProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledAllocationProfileStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledAllocationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled allocation profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedExposure() {
        return Math.round((approvalLimit + floorValue) * 100.0) / 100.0;
    }

    public ScheduledAllocationProfile copy() {
        return new ScheduledAllocationProfile(
                code,
                label,
                fiscalPeriod,
                counterparty,
                score,
                currency,
                floorValue,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
