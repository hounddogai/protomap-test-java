package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.List;

public final class RegionalJournalGroupRules {
    private RegionalJournalGroupRules() {}

    public static RegionalJournalGroupValidator defaultRegionalJournalGroupValidator() {
        return new RegionalJournalGroupValidator(
                new ArrayList<>(List.of(
                        new RegionalJournalGroupWeightRangeRule(7.6, 2687.1),
                        new RegionalJournalGroupCodeLengthRule(32),
                        new RegionalJournalGroupAmountRangeRule(3.9, 1280.7),
                        new RegionalJournalGroupRequiredInvoiceRefRule("regional journal group needs this field"),
                        new RegionalJournalGroupCodePrefixRule("Q"),
                        new RegionalJournalGroupRequiredLabelRule("regional journal group needs this field"))));
    }
}
