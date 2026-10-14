package com.acme.finance.investor.capitalcall.cycle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a capital call allocation and its current status. */
public final class CapitalCallAllocation {
    private final String code;
    private String label;
    private final int quantity;
    private double threshold;
    private String externalRef;
    private final String entityCode;
    private int limit;
    private final double rate;
    private final Map<String, String> attributes;
    private final boolean active;
    private CapitalCallAllocationStatus status;

    public CapitalCallAllocation(
            String code,
            String label,
            int quantity,
            double threshold,
            String externalRef,
            String entityCode,
            int limit,
            double rate,
            Map<String, String> attributes,
            boolean active,
            CapitalCallAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.threshold = threshold;
        this.externalRef = externalRef;
        this.entityCode = entityCode;
        this.limit = limit;
        this.rate = rate;
        this.attributes = attributes;
        this.active = active;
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

    public int getQuantity() {
        return quantity;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public double getRate() {
        return rate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isActive() {
        return active;
    }

    public CapitalCallAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallAllocationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CapitalCallAllocationStatus next) {
        switch (status) {
            case IDLE -> {
                return next == CapitalCallAllocationStatus.WARMING || next == CapitalCallAllocationStatus.READY;
            }
            case WARMING -> {
                return next == CapitalCallAllocationStatus.READY || next == CapitalCallAllocationStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call allocation %s cannot move from %s to %s", code, status, next));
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

    public double weightedValue() {
        return Math.round(((double) quantity - (double) limit) * 100.0) / 100.0;
    }

    public CapitalCallAllocation copy() {
        return new CapitalCallAllocation(
                code,
                label,
                quantity,
                threshold,
                externalRef,
                entityCode,
                limit,
                rate,
                attributes,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
