package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One capped policy breach adjustment, with what the planners need to act on it. */
public final class CappedPolicyBreachAdjustment {
    private String code;
    private String label;
    private final Map<String, String> attributes;
    private int valueDate;
    private double amount;
    private CappedPolicyBreachAdjustmentStatus status;

    public CappedPolicyBreachAdjustment(
            String code,
            String label,
            Map<String, String> attributes,
            int valueDate,
            double amount,
            CappedPolicyBreachAdjustmentStatus status) {
        this.code = code;
        this.label = label;
        this.attributes = attributes;
        this.valueDate = valueDate;
        this.amount = amount;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public CappedPolicyBreachAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(CappedPolicyBreachAdjustmentStatus status) {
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

    public boolean canMoveTo(CappedPolicyBreachAdjustmentStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == CappedPolicyBreachAdjustmentStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == CappedPolicyBreachAdjustmentStatus.SUSPENDED || next == CappedPolicyBreachAdjustmentStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == CappedPolicyBreachAdjustmentStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CappedPolicyBreachAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped policy breach adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped policy breach adjustment", code);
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
        return Math.round((amount + (double) valueDate) * 100.0) / 100.0;
    }

    public CappedPolicyBreachAdjustment copy() {
        return new CappedPolicyBreachAdjustment(code, label, attributes, valueDate, amount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
