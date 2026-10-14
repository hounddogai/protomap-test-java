package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.text.Text;

/** A scheduled reconciliation audit. Its code is unique within a tenant. */
public final class ScheduledReconciliationAudit {
    private final String code;
    private final String name;
    private final double weight;
    private final double floorValue;
    private final String timezone;
    private final double interestRate;
    private final double score;
    private final int capacity;
    private ScheduledReconciliationAuditStatus status;

    public ScheduledReconciliationAudit(
            String code,
            String name,
            double weight,
            double floorValue,
            String timezone,
            double interestRate,
            double score,
            int capacity,
            ScheduledReconciliationAuditStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.floorValue = floorValue;
        this.timezone = timezone;
        this.interestRate = interestRate;
        this.score = score;
        this.capacity = capacity;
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

    public double getFloorValue() {
        return floorValue;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getScore() {
        return score;
    }

    public int getCapacity() {
        return capacity;
    }

    public ScheduledReconciliationAuditStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledReconciliationAuditStatus status) {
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

    public boolean canMoveTo(ScheduledReconciliationAuditStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ScheduledReconciliationAuditStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ScheduledReconciliationAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled reconciliation audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round((interestRate - score) * 100.0) / 100.0;
    }

    public ScheduledReconciliationAudit copy() {
        return new ScheduledReconciliationAudit(
                code,
                name,
                weight,
                floorValue,
                timezone,
                interestRate,
                score,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
