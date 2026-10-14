package com.acme.finance.leasing.amortization.amortizationcycle;

import com.acme.finance.kit.text.Text;

/** A amortization segment. Its code is unique within a tenant. */
public final class AmortizationSegment {
    private final String code;
    private final String label;
    private final String unit;
    private final double margin;
    private int createdAt;
    private AmortizationSegmentStatus status;

    public AmortizationSegment(
            String code,
            String label,
            String unit,
            double margin,
            int createdAt,
            AmortizationSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.margin = margin;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getUnit() {
        return unit;
    }

    public double getMargin() {
        return margin;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public AmortizationSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationSegmentStatus status) {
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

    public boolean canMoveTo(AmortizationSegmentStatus next) {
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
                return next == AmortizationSegmentStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == AmortizationSegmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AmortizationSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedVolume() {
        return Math.round((margin - (double) createdAt) * 100.0) / 100.0;
    }

    public AmortizationSegment copy() {
        return new AmortizationSegment(code, label, unit, margin, createdAt, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
