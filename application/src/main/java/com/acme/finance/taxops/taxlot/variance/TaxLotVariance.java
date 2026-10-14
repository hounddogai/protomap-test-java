package com.acme.finance.taxops.taxlot.variance;

import com.acme.finance.kit.text.Text;

/** A tax lot variance. Its code is unique within a tenant. */
public final class TaxLotVariance {
    private String code;
    private String label;
    private int quantity;
    private double ceiling;
    private final boolean visible;
    private TaxLotVarianceStatus status;

    public TaxLotVariance(
            String code,
            String label,
            int quantity,
            double ceiling,
            boolean visible,
            TaxLotVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.ceiling = ceiling;
        this.visible = visible;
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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public boolean isVisible() {
        return visible;
    }

    public TaxLotVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotVarianceStatus status) {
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

    public boolean canMoveTo(TaxLotVarianceStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(TaxLotVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedValue() {
        return Math.round(((double) quantity + ceiling) * 100.0) / 100.0;
    }

    public TaxLotVariance copy() {
        return new TaxLotVariance(code, label, quantity, ceiling, visible, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
