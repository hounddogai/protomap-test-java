package com.acme.finance.cashmgmt.cashposition.quota;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A default cash position assignment. Its code is unique within a tenant. */
public final class DefaultCashPositionAssignment {
    private final String code;
    private String label;
    private double floorValue;
    private final double taxRate;
    private final double amount;
    private final int graceDays;
    private String notes;
    private final Map<String, String> attributes;
    private DefaultCashPositionAssignmentStatus status;

    public DefaultCashPositionAssignment(
            String code,
            String label,
            double floorValue,
            double taxRate,
            double amount,
            int graceDays,
            String notes,
            Map<String, String> attributes,
            DefaultCashPositionAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.floorValue = floorValue;
        this.taxRate = taxRate;
        this.amount = amount;
        this.graceDays = graceDays;
        this.notes = notes;
        this.attributes = attributes;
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

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getAmount() {
        return amount;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public DefaultCashPositionAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultCashPositionAssignmentStatus status) {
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

    public boolean canMoveTo(DefaultCashPositionAssignmentStatus next) {
        switch (status) {
            case OPEN -> {
                return next == DefaultCashPositionAssignmentStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(DefaultCashPositionAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default cash position assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedVolume() {
        return Math.round((taxRate - (double) graceDays) * 100.0) / 100.0;
    }

    public DefaultCashPositionAssignment copy() {
        return new DefaultCashPositionAssignment(
                code,
                label,
                floorValue,
                taxRate,
                amount,
                graceDays,
                notes,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
