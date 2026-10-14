package com.acme.finance.taxops.taxreturn.plan;

import com.acme.finance.kit.text.Text;

/** The record of a scheduled tax return request and its current status. */
public final class ScheduledTaxReturnRequest {
    private String code;
    private String label;
    private final double ceiling;
    private final boolean archived;
    private int updatedAt;
    private final String entityCode;
    private ScheduledTaxReturnRequestStatus status;

    public ScheduledTaxReturnRequest(
            String code,
            String label,
            double ceiling,
            boolean archived,
            int updatedAt,
            String entityCode,
            ScheduledTaxReturnRequestStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.archived = archived;
        this.updatedAt = updatedAt;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getCeiling() {
        return ceiling;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public ScheduledTaxReturnRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledTaxReturnRequestStatus status) {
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

    public boolean canMoveTo(ScheduledTaxReturnRequestStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ScheduledTaxReturnRequestStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ScheduledTaxReturnRequestStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledTaxReturnRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled tax return request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedVolume() {
        return Math.round(ceiling * (double) updatedAt * 100.0) / 100.0;
    }

    public ScheduledTaxReturnRequest copy() {
        return new ScheduledTaxReturnRequest(code, label, ceiling, archived, updatedAt, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
