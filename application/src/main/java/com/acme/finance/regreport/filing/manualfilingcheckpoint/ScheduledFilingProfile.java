package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import com.acme.finance.kit.text.Text;

/** A scheduled filing profile. Its code is unique within a tenant. */
public final class ScheduledFilingProfile {
    private final String code;
    private final String label;
    private final boolean visible;
    private final String unit;
    private final String locale;
    private final String entityCode;
    private final double score;
    private int updatedAt;
    private final String ownerId;
    private ScheduledFilingProfileStatus status;

    public ScheduledFilingProfile(
            String code,
            String label,
            boolean visible,
            String unit,
            String locale,
            String entityCode,
            double score,
            int updatedAt,
            String ownerId,
            ScheduledFilingProfileStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.unit = unit;
        this.locale = locale;
        this.entityCode = entityCode;
        this.score = score;
        this.updatedAt = updatedAt;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getUnit() {
        return unit;
    }

    public String getLocale() {
        return locale;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getScore() {
        return score;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public ScheduledFilingProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledFilingProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledFilingProfileStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScheduledFilingProfileStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ScheduledFilingProfileStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ScheduledFilingProfileStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledFilingProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled filing profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedTotal() {
        return Math.round(score * (double) updatedAt * 100.0) / 100.0;
    }

    public ScheduledFilingProfile copy() {
        return new ScheduledFilingProfile(
                code,
                label,
                visible,
                unit,
                locale,
                entityCode,
                score,
                updatedAt,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
