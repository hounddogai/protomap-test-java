package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a standalone price estimate and its current status. */
public final class StandalonePriceEstimate {
    private final String code;
    private final String label;
    private final String entityCode;
    private final int limit;
    private final boolean visible;
    private int revision;
    private final int valueDate;
    private final String externalRef;
    private final String summary;
    private StandalonePriceEstimateStatus status;

    public StandalonePriceEstimate(
            String code,
            String label,
            String entityCode,
            int limit,
            boolean visible,
            int revision,
            int valueDate,
            String externalRef,
            String summary,
            StandalonePriceEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.limit = limit;
        this.visible = visible;
        this.revision = revision;
        this.valueDate = valueDate;
        this.externalRef = externalRef;
        this.summary = summary;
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

    public int getLimit() {
        return limit;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getSummary() {
        return summary;
    }

    public StandalonePriceEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceEstimateStatus status) {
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

    public boolean canMoveTo(StandalonePriceEstimateStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StandalonePriceEstimateStatus.REVOKED;
            }
            case GRANTED -> {
                return next == StandalonePriceEstimateStatus.REVOKED || next == StandalonePriceEstimateStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == StandalonePriceEstimateStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePriceEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveLoad() {
        return Math.round(((double) limit + (double) valueDate) * 100.0) / 100.0;
    }

    public StandalonePriceEstimate copy() {
        return new StandalonePriceEstimate(
                code,
                label,
                entityCode,
                limit,
                visible,
                revision,
                valueDate,
                externalRef,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
