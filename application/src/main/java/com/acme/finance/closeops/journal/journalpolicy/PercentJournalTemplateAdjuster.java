package com.acme.finance.closeops.journal.journalpolicy;

public record PercentJournalTemplateAdjuster(double percent) implements JournalTemplateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(JournalTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
