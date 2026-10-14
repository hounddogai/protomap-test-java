package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.text.Text;

/** A accrual mapping as the accrual team keeps it. */
public final class AccrualMapping {
    private String code;
    private final String label;
    private final double threshold;
    private final int batchSize;
    private String reviewer;
    private final boolean active;
    private final boolean visible;
    private String entityCode;
    private AccrualMappingStatus status;

    public AccrualMapping(
            String code,
            String label,
            double threshold,
            int batchSize,
            String reviewer,
            boolean active,
            boolean visible,
            String entityCode,
            AccrualMappingStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.batchSize = batchSize;
        this.reviewer = reviewer;
        this.active = active;
        this.visible = visible;
        this.entityCode = entityCode;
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

    public double getThreshold() {
        return threshold;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public AccrualMappingStatus getStatus() {
        return status;
    }

    public void setStatus(AccrualMappingStatus status) {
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

    public boolean canMoveTo(AccrualMappingStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == AccrualMappingStatus.REVOKED;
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

    public void moveTo(AccrualMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("accrual mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedValue() {
        return Math.round((threshold - (double) batchSize) * 100.0) / 100.0;
    }

    public AccrualMapping copy() {
        return new AccrualMapping(code, label, threshold, batchSize, reviewer, active, visible, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
