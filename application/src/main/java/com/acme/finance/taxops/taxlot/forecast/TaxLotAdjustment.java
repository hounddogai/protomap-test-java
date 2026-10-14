package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.text.Text;

/** A tax lot adjustment as the tax lot team keeps it. */
public final class TaxLotAdjustment {
    private final String code;
    private final String label;
    private final double fxRate;
    private final String category;
    private final int valueDate;
    private TaxLotAdjustmentStatus status;

    public TaxLotAdjustment(
            String code,
            String label,
            double fxRate,
            String category,
            int valueDate,
            TaxLotAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.category = category;
        this.valueDate = valueDate;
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

    public String getCategory() {
        return category;
    }

    public int getValueDate() {
        return valueDate;
    }

    public TaxLotAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotAdjustmentStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == TaxLotAdjustmentStatus.PENDING;
            }
            case PENDING -> {
                return next == TaxLotAdjustmentStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == TaxLotAdjustmentStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedLoad() {
        return Math.round(fxRate * (double) valueDate * 100.0) / 100.0;
    }

    public TaxLotAdjustment copy() {
        return new TaxLotAdjustment(code, label, fxRate, category, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
