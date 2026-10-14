package com.acme.finance.credit.rating.overrideitem;

import com.acme.finance.kit.text.Text;

/** A capped rating override. Its code is unique within a tenant. */
public final class CappedRatingOverride {
    private final String code;
    private String label;
    private double weight;
    private final int tenorDays;
    private final double taxRate;
    private CappedRatingOverrideStatus status;

    public CappedRatingOverride(
            String code,
            String label,
            double weight,
            int tenorDays,
            double taxRate,
            CappedRatingOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.weight = weight;
        this.tenorDays = tenorDays;
        this.taxRate = taxRate;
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

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public CappedRatingOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(CappedRatingOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedRatingOverrideStatus next) {
        switch (status) {
            case NEW -> {
                return next == CappedRatingOverrideStatus.QUEUED || next == CappedRatingOverrideStatus.RUNNING;
            }
            case QUEUED -> {
                return next == CappedRatingOverrideStatus.RUNNING || next == CappedRatingOverrideStatus.DONE;
            }
            case RUNNING -> {
                return next == CappedRatingOverrideStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedRatingOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped rating override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped rating override", code);
    }

    public double projectedExposure() {
        return Math.round((weight + taxRate) * 100.0) / 100.0;
    }

    public CappedRatingOverride copy() {
        return new CappedRatingOverride(code, label, weight, tenorDays, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
