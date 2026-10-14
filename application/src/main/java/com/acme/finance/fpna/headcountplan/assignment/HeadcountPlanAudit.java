package com.acme.finance.fpna.headcountplan.assignment;

import com.acme.finance.kit.text.Text;

/** A headcount plan audit. Its code is unique within a tenant. */
public final class HeadcountPlanAudit {
    private final String code;
    private final String label;
    private final String entityCode;
    private int expiresAt;
    private final String timezone;
    private final boolean archived;
    private final double threshold;
    private final int attempts;
    private HeadcountPlanAuditStatus status;

    public HeadcountPlanAudit(
            String code,
            String label,
            String entityCode,
            int expiresAt,
            String timezone,
            boolean archived,
            double threshold,
            int attempts,
            HeadcountPlanAuditStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.expiresAt = expiresAt;
        this.timezone = timezone;
        this.archived = archived;
        this.threshold = threshold;
        this.attempts = attempts;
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

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getAttempts() {
        return attempts;
    }

    public HeadcountPlanAuditStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanAuditStatus status) {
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

    public boolean canMoveTo(HeadcountPlanAuditStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == HeadcountPlanAuditStatus.PENDING;
            }
            case PENDING -> {
                return next == HeadcountPlanAuditStatus.ACTIVE || next == HeadcountPlanAuditStatus.SUSPENDED;
            }
            case ACTIVE -> {
                return next == HeadcountPlanAuditStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedLoad() {
        return Math.round(((double) expiresAt + (double) attempts) * 100.0) / 100.0;
    }

    public HeadcountPlanAudit copy() {
        return new HeadcountPlanAudit(
                code,
                label,
                entityCode,
                expiresAt,
                timezone,
                archived,
                threshold,
                attempts,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
