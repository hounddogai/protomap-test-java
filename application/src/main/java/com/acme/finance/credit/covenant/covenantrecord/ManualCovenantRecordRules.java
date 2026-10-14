package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.List;

public final class ManualCovenantRecordRules {
    private ManualCovenantRecordRules() {}

    public static ManualCovenantRecordValidator defaultManualCovenantRecordValidator() {
        return new ManualCovenantRecordValidator(
                new ArrayList<>(List.of(
                        new ManualCovenantRecordTitleLengthRule(120),
                        new ManualCovenantRecordTagsLimitRule(32, new ArrayList<>(List.of("rolling", "lenient"))),
                        new ManualCovenantRecordRequiredTitleRule("manual covenant record needs an entry"))));
    }
}
