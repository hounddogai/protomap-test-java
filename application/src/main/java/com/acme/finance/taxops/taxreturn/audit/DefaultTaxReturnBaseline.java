package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A default tax return baseline. Its code is unique within a tenant. */
public final class DefaultTaxReturnBaseline {
    private final String code;
    private String label;
    private final Map<String, String> attributes;
    private final String description;
    private String source;
    private double floorValue;
    private DefaultTaxReturnBaselineStatus status;

    public DefaultTaxReturnBaseline(
            String code,
            String label,
            Map<String, String> attributes,
            String description,
            String source,
            double floorValue,
            DefaultTaxReturnBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.attributes = attributes;
        this.description = description;
        this.source = source;
        this.floorValue = floorValue;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getDescription() {
        return description;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public DefaultTaxReturnBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultTaxReturnBaselineStatus status) {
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

    public boolean canMoveTo(DefaultTaxReturnBaselineStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == DefaultTaxReturnBaselineStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == DefaultTaxReturnBaselineStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DefaultTaxReturnBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default tax return baseline %s cannot move from %s to %s", code, status, next));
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

    public double measuredValue() {
        return floorValue;
    }

    public DefaultTaxReturnBaseline copy() {
        return new DefaultTaxReturnBaseline(code, label, attributes, description, source, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
