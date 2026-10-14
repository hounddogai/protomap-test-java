package com.acme.finance.regreport.statutoryreturn.template;

public record StatutoryReturnTemplatePriorityOffsetAdjuster(double weight) implements StatutoryReturnTemplateModifier {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnTemplate item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
