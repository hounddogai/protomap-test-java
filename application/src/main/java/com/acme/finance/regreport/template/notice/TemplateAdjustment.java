package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.text.Text;

/** A template adjustment. Its code is unique within a tenant. */
public final class TemplateAdjustment {
    private String code;
    private String name;
    private String fiscalPeriod;
    private double margin;
    private final boolean visible;
    private double taxRate;
    private TemplateAdjustmentStatus status;

    public TemplateAdjustment(
            String code,
            String name,
            String fiscalPeriod,
            double margin,
            boolean visible,
            double taxRate,
            TemplateAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.margin = margin;
        this.visible = visible;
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

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public TemplateAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateAdjustmentStatus status) {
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

    public boolean canMoveTo(TemplateAdjustmentStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == TemplateAdjustmentStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == TemplateAdjustmentStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == TemplateAdjustmentStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(TemplateAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netTotal() {
        return Math.round(taxRate * margin * 100.0) / 100.0;
    }

    public TemplateAdjustment copy() {
        return new TemplateAdjustment(code, name, fiscalPeriod, margin, visible, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
