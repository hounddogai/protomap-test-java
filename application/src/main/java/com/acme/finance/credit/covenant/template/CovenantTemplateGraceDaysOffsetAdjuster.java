package com.acme.finance.credit.covenant.template;

public record CovenantTemplateGraceDaysOffsetAdjuster(double weight) implements CovenantTemplateFactor {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(CovenantTemplate item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
