package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.text.Text;

/** The record of a tiered cash position manifest and its current status. */
public final class TieredCashPositionManifest {
    private final String code;
    private final String label;
    private final double fxRate;
    private final int capacity;
    private final String description;
    private TieredCashPositionManifestStatus status;

    public TieredCashPositionManifest(
            String code,
            String label,
            double fxRate,
            int capacity,
            String description,
            TieredCashPositionManifestStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.capacity = capacity;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getDescription() {
        return description;
    }

    public TieredCashPositionManifestStatus getStatus() {
        return status;
    }

    public void setStatus(TieredCashPositionManifestStatus status) {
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

    public boolean canMoveTo(TieredCashPositionManifestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == TieredCashPositionManifestStatus.IN_PROGRESS || next == TieredCashPositionManifestStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == TieredCashPositionManifestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(TieredCashPositionManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered cash position manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netExposure() {
        return Math.round(fxRate * (double) capacity * 100.0) / 100.0;
    }

    public TieredCashPositionManifest copy() {
        return new TieredCashPositionManifest(code, label, fxRate, capacity, description, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
