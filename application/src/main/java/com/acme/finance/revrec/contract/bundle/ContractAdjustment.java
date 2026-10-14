package com.acme.finance.revrec.contract.bundle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a contract adjustment and its current status. */
public final class ContractAdjustment {
    private String code;
    private String label;
    private final int graceDays;
    private final double floorValue;
    private final Map<String, String> attributes;
    private final String notes;
    private ContractAdjustmentStatus status;

    public ContractAdjustment(
            String code,
            String label,
            int graceDays,
            double floorValue,
            Map<String, String> attributes,
            String notes,
            ContractAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.floorValue = floorValue;
        this.attributes = attributes;
        this.notes = notes;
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

    public int getGraceDays() {
        return graceDays;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getNotes() {
        return notes;
    }

    public ContractAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(ContractAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ContractAdjustmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ContractAdjustmentStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == ContractAdjustmentStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ContractAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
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

    public double netExposure() {
        return Math.round((floorValue + (double) graceDays) * 100.0) / 100.0;
    }

    public ContractAdjustment copy() {
        return new ContractAdjustment(code, label, graceDays, floorValue, attributes, notes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
