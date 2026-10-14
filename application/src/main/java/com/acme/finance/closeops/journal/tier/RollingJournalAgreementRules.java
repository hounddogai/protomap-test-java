package com.acme.finance.closeops.journal.tier;

import java.util.ArrayList;
import java.util.List;

public final class RollingJournalAgreementRules {
    private RollingJournalAgreementRules() {}

    public static RollingJournalAgreementValidator defaultRollingJournalAgreementValidator() {
        return new RollingJournalAgreementValidator(
                new ArrayList<>(List.of(
                        new RollingJournalAgreementCodeLengthRule(32),
                        new RollingJournalAgreementLimitRangeRule(32, 64),
                        new RollingJournalAgreementRequiredOwnerIdRule("rolling journal agreement needs an entry"),
                        new RollingJournalAgreementRequiredCodeRule("rolling journal agreement needs an entry"),
                        new RollingJournalAgreementDiscountRangeRule(7.9, 1373.3),
                        new RollingJournalAgreementRequiredContactEmailRule("rolling journal agreement needs an entry"))));
    }
}
