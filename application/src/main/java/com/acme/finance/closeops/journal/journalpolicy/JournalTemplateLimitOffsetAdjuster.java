package com.acme.finance.closeops.journal.journalpolicy;

public record JournalTemplateLimitOffsetAdjuster(double weight) implements JournalTemplateModifier {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(JournalTemplate item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
