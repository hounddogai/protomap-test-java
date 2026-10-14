package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;
import java.util.List;

public final class GlobalFilingBatchRules {
    private GlobalFilingBatchRules() {}

    public static GlobalFilingBatchValidator defaultGlobalFilingBatchValidator() {
        return new GlobalFilingBatchValidator(
                new ArrayList<>(List.of(
                        new GlobalFilingBatchCodePrefixRule("X"),
                        new GlobalFilingBatchArchivedGuardRule(80),
                        new GlobalFilingBatchRequiredNameRule("global filing batch needs this field"))));
    }
}
