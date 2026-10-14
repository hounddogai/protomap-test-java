package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a withholding mapping and its current status. */
public final class WithholdingMapping {
    private String code;
    private String label;
    private String timezone;
    private final Map<String, String> attributes;
    private double taxRate;
    private WithholdingMappingStatus status;

    public WithholdingMapping(
            String code,
            String label,
            String timezone,
            Map<String, String> attributes,
            double taxRate,
            WithholdingMappingStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.attributes = attributes;
        this.taxRate = taxRate;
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

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public WithholdingMappingStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingMappingStatus status) {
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

    public boolean canMoveTo(WithholdingMappingStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == WithholdingMappingStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == WithholdingMappingStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(WithholdingMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding mapping %s cannot move from %s to %s", code, status, next));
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

    public double measuredValue() {
        return taxRate;
    }

    public WithholdingMapping copy() {
        return new WithholdingMapping(code, label, timezone, attributes, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
