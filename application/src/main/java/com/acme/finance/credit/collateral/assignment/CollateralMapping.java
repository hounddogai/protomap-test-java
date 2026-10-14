package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.text.Text;

/** A collateral mapping. Its code is unique within a tenant. */
public final class CollateralMapping {
    private final String code;
    private final String label;
    private int expiresAt;
    private final String unit;
    private final boolean pinned;
    private CollateralMappingStatus status;

    public CollateralMapping(
            String code,
            String label,
            int expiresAt,
            String unit,
            boolean pinned,
            CollateralMappingStatus status) {
        this.code = code;
        this.label = label;
        this.expiresAt = expiresAt;
        this.unit = unit;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getUnit() {
        return unit;
    }

    public boolean isPinned() {
        return pinned;
    }

    public CollateralMappingStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralMappingStatus status) {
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

    public boolean canMoveTo(CollateralMappingStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == CollateralMappingStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CollateralMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return (double) expiresAt;
    }

    public CollateralMapping copy() {
        return new CollateralMapping(code, label, expiresAt, unit, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
