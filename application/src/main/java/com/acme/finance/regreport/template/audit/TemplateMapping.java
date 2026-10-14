package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.text.Text;

/** A template mapping as the template team keeps it. */
public final class TemplateMapping {
    private final String code;
    private final String name;
    private String glAccount;
    private String unit;
    private final String country;
    private int quantity;
    private TemplateMappingStatus status;

    public TemplateMapping(
            String code,
            String name,
            String glAccount,
            String unit,
            String country,
            int quantity,
            TemplateMappingStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.unit = unit;
        this.country = country;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public TemplateMappingStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateMappingStatus status) {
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

    public boolean canMoveTo(TemplateMappingStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == TemplateMappingStatus.REVOKED || next == TemplateMappingStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == TemplateMappingStatus.REVOKED || next == TemplateMappingStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "template mapping", code);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public TemplateMapping copy() {
        return new TemplateMapping(code, name, glAccount, unit, country, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
