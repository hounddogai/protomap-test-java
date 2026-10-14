package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled lease estimate and its current status. */
public final class ScheduledLeaseEstimate {
    private final String code;
    private final String label;
    private final String ownerId;
    private final int attempts;
    private final String unit;
    private final String entityCode;
    private final String title;
    private final double discount;
    private final double threshold;
    private final boolean archived;
    private ScheduledLeaseEstimateStatus status;

    public ScheduledLeaseEstimate(
            String code,
            String label,
            String ownerId,
            int attempts,
            String unit,
            String entityCode,
            String title,
            double discount,
            double threshold,
            boolean archived,
            ScheduledLeaseEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.attempts = attempts;
        this.unit = unit;
        this.entityCode = entityCode;
        this.title = title;
        this.discount = discount;
        this.threshold = threshold;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getUnit() {
        return unit;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getTitle() {
        return title;
    }

    public double getDiscount() {
        return discount;
    }

    public double getThreshold() {
        return threshold;
    }

    public boolean isArchived() {
        return archived;
    }

    public ScheduledLeaseEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledLeaseEstimateStatus status) {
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

    public boolean canMoveTo(ScheduledLeaseEstimateStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ScheduledLeaseEstimateStatus.REVOKED || next == ScheduledLeaseEstimateStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == ScheduledLeaseEstimateStatus.REVOKED;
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

    public void moveTo(ScheduledLeaseEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled lease estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled lease estimate", code);
    }

    public double adjustedTotal() {
        return Math.round(((double) attempts + threshold) * 100.0) / 100.0;
    }

    public ScheduledLeaseEstimate copy() {
        return new ScheduledLeaseEstimate(
                code,
                label,
                ownerId,
                attempts,
                unit,
                entityCode,
                title,
                discount,
                threshold,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
