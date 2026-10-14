package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.text.Text;

/** The record of a renewal budget and its current status. */
public final class RenewalBudget {
    private final String code;
    private final String title;
    private final double maximum;
    private final String checksum;
    private final double score;
    private final String costCenter;
    private int createdAt;
    private final String unit;
    private final String ownerId;
    private final String entityCode;
    private final double exposure;
    private RenewalBudgetStatus status;

    public RenewalBudget(
            String code,
            String title,
            double maximum,
            String checksum,
            double score,
            String costCenter,
            int createdAt,
            String unit,
            String ownerId,
            String entityCode,
            double exposure,
            RenewalBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.checksum = checksum;
        this.score = score;
        this.costCenter = costCenter;
        this.createdAt = createdAt;
        this.unit = unit;
        this.ownerId = ownerId;
        this.entityCode = entityCode;
        this.exposure = exposure;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getScore() {
        return score;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getUnit() {
        return unit;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getExposure() {
        return exposure;
    }

    public RenewalBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalBudgetStatus status) {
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

    public boolean canMoveTo(RenewalBudgetStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == RenewalBudgetStatus.IN_PROGRESS || next == RenewalBudgetStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == RenewalBudgetStatus.COMPLETED || next == RenewalBudgetStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RenewalBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netLoad() {
        return Math.round((score - exposure) * 100.0) / 100.0;
    }

    public RenewalBudget copy() {
        return new RenewalBudget(
                code,
                title,
                maximum,
                checksum,
                score,
                costCenter,
                createdAt,
                unit,
                ownerId,
                entityCode,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
