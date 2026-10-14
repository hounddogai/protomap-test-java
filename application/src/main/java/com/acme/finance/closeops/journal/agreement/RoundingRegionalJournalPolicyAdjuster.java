package com.acme.finance.closeops.journal.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalJournalPolicyAdjuster(double step) implements RegionalJournalPolicyModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalJournalPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
