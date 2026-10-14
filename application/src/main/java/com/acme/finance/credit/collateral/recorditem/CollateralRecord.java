package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a collateral record and its current status. */
public final class CollateralRecord {
    private final String code;
    private String label;
    private int endsAt;
    private String unit;
    private final String description;
    private final boolean visible;
    private CollateralRecordStatus status;

    public CollateralRecord(
            String code,
            String label,
            int endsAt,
            String unit,
            String description,
            boolean visible,
            CollateralRecordStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.unit = unit;
        this.description = description;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getDescription() {
        return description;
    }

    public boolean isVisible() {
        return visible;
    }

    public CollateralRecordStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CollateralRecordStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CollateralRecordStatus.IN_REVIEW || next == CollateralRecordStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == CollateralRecordStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CollateralRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "collateral record", code);
    }

    public double measuredValue() {
        return (double) endsAt;
    }

    public CollateralRecord copy() {
        return new CollateralRecord(code, label, endsAt, unit, description, visible, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
