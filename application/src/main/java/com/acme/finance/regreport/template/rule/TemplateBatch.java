package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.text.Text;

/** A template batch as the template team keeps it. */
public final class TemplateBatch {
    private String code;
    private final String label;
    private String unit;
    private String country;
    private final String segment;
    private final int quantity;
    private TemplateBatchStatus status;

    public TemplateBatch(
            String code,
            String label,
            String unit,
            String country,
            String segment,
            int quantity,
            TemplateBatchStatus status) {
        this.code = code;
        this.label = label;
        this.unit = unit;
        this.country = country;
        this.segment = segment;
        this.quantity = quantity;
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

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getSegment() {
        return segment;
    }

    public int getQuantity() {
        return quantity;
    }

    public TemplateBatchStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateBatchStatus status) {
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

    public boolean canMoveTo(TemplateBatchStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == TemplateBatchStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public TemplateBatch copy() {
        return new TemplateBatch(code, label, unit, country, segment, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
