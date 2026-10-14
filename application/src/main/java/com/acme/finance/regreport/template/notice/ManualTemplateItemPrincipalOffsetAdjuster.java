package com.acme.finance.regreport.template.notice;

public record ManualTemplateItemPrincipalOffsetAdjuster(double weight) implements ManualTemplateItemAdjuster {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(ManualTemplateItem item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
