package com.acme.finance.taxops.taxlot.rollup;

import com.acme.finance.kit.text.Text;

/** A tax lot segment. Its code is unique within a tenant. */
public final class TaxLotSegment {
    private final String code;
    private final String label;
    private String timezone;
    private final int limit;
    private final String entityCode;
    private TaxLotSegmentStatus status;

    public TaxLotSegment(
            String code,
            String label,
            String timezone,
            int limit,
            String entityCode,
            TaxLotSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.limit = limit;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public int getLimit() {
        return limit;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public TaxLotSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotSegmentStatus status) {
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

    public boolean canMoveTo(TaxLotSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == TaxLotSegmentStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxLotSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return (double) limit;
    }

    public TaxLotSegment copy() {
        return new TaxLotSegment(code, label, timezone, limit, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
