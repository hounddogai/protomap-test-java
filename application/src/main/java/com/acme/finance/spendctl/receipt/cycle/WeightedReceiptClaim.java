package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A weighted receipt claim. Its code is unique within a tenant. */
public final class WeightedReceiptClaim {
    private String code;
    private String name;
    private final Map<String, String> attributes;
    private final int priority;
    private final double taxRate;
    private WeightedReceiptClaimStatus status;

    public WeightedReceiptClaim(
            String code,
            String name,
            Map<String, String> attributes,
            int priority,
            double taxRate,
            WeightedReceiptClaimStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.priority = priority;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getPriority() {
        return priority;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public WeightedReceiptClaimStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedReceiptClaimStatus status) {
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

    public boolean canMoveTo(WeightedReceiptClaimStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == WeightedReceiptClaimStatus.SCHEDULED || next == WeightedReceiptClaimStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == WeightedReceiptClaimStatus.COMPLETED || next == WeightedReceiptClaimStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedReceiptClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted receipt claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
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

    public double projectedLoad() {
        return Math.round((double) priority * taxRate * 100.0) / 100.0;
    }

    public WeightedReceiptClaim copy() {
        return new WeightedReceiptClaim(code, name, attributes, priority, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
