package com.acme.finance.closeops.journal.audit;

public record PercentGlobalJournalGroupAdjuster(double percent) implements GlobalJournalGroupModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalJournalGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
