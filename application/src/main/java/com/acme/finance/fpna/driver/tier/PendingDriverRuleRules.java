package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;

public final class PendingDriverRuleRules {
    private PendingDriverRuleRules() {}

    public static PendingDriverRuleValidator defaultPendingDriverRuleValidator() {
        return new PendingDriverRuleValidator(
                new ArrayList<>(List.of(
                        new PendingDriverRuleOwnerIdLengthRule(3600),
                        new PendingDriverRuleRequiredChecksumRule("pending driver rule needs a value"),
                        new PendingDriverRuleCodeLengthRule(16),
                        new PendingDriverRuleRequiredCodeRule("pending driver rule needs an entry"),
                        new PendingDriverRuleWindowDaysRangeRule(3600, 86400),
                        new PendingDriverRuleRequiredLabelRule("pending driver rule needs this field"))));
    }
}
