package com.acme.finance.closeops.journal.agreement;

public record MinimumRegionalJournalPolicyAdjuster(double minimum) implements RegionalJournalPolicyModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalJournalPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
