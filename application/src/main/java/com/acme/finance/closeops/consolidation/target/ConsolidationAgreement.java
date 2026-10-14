package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.text.Text;

/** One consolidation agreement, with what the planners need to act on it. */
public final class ConsolidationAgreement {
    private final String code;
    private final String label;
    private final int durationMinutes;
    private int createdAt;
    private final String counterparty;
    private final double floorValue;
    private final int retries;
    private final String category;
    private ConsolidationAgreementStatus status;

    public ConsolidationAgreement(
            String code,
            String label,
            int durationMinutes,
            int createdAt,
            String counterparty,
            double floorValue,
            int retries,
            String category,
            ConsolidationAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.createdAt = createdAt;
        this.counterparty = counterparty;
        this.floorValue = floorValue;
        this.retries = retries;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getRetries() {
        return retries;
    }

    public String getCategory() {
        return category;
    }

    public ConsolidationAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationAgreementStatus status) {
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

    public boolean canMoveTo(ConsolidationAgreementStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ConsolidationAgreementStatus.COMPLETED || next == ConsolidationAgreementStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ConsolidationAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netLoad() {
        return Math.round(((double) createdAt - (double) durationMinutes) * 100.0) / 100.0;
    }

    public ConsolidationAgreement copy() {
        return new ConsolidationAgreement(
                code,
                label,
                durationMinutes,
                createdAt,
                counterparty,
                floorValue,
                retries,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
