package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.text.Text;

/** The record of a consolidation tier and its current status. */
public final class ConsolidationTier {
    private final String code;
    private String name;
    private int retries;
    private String unit;
    private double margin;
    private final int capacity;
    private final String label;
    private final String category;
    private ConsolidationTierStatus status;

    public ConsolidationTier(
            String code,
            String name,
            int retries,
            String unit,
            double margin,
            int capacity,
            String label,
            String category,
            ConsolidationTierStatus status) {
        this.code = code;
        this.name = name;
        this.retries = retries;
        this.unit = unit;
        this.margin = margin;
        this.capacity = capacity;
        this.label = label;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getLabel() {
        return label;
    }

    public String getCategory() {
        return category;
    }

    public ConsolidationTierStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ConsolidationTierStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ConsolidationTierStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == ConsolidationTierStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "consolidation tier", code);
    }

    public double projectedExposure() {
        return Math.round((double) retries * (double) capacity * 100.0) / 100.0;
    }

    public ConsolidationTier copy() {
        return new ConsolidationTier(code, name, retries, unit, margin, capacity, label, category, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
