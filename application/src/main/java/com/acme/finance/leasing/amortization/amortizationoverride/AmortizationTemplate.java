package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A amortization template. Its code is unique within a tenant. */
public final class AmortizationTemplate {
    private String code;
    private String label;
    private String externalRef;
    private final Map<String, String> attributes;
    private final double taxRate;
    private String unit;
    private AmortizationTemplateStatus status;

    public AmortizationTemplate(
            String code,
            String label,
            String externalRef,
            Map<String, String> attributes,
            double taxRate,
            String unit,
            AmortizationTemplateStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.attributes = attributes;
        this.taxRate = taxRate;
        this.unit = unit;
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

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public AmortizationTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationTemplateStatus status) {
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

    public boolean canMoveTo(AmortizationTemplateStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AmortizationTemplateStatus.WARMING || next == AmortizationTemplateStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == AmortizationTemplateStatus.DRAINING || next == AmortizationTemplateStatus.STOPPED;
            }
            case DRAINING -> {
                return next == AmortizationTemplateStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(AmortizationTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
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

    public AmortizationTemplate copy() {
        return new AmortizationTemplate(code, label, externalRef, attributes, taxRate, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
