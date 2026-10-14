package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public final class GlobalCapitalCallMappingRules {
    private GlobalCapitalCallMappingRules() {}

    public static GlobalCapitalCallMappingValidator defaultGlobalCapitalCallMappingValidator() {
        return new GlobalCapitalCallMappingValidator(
                new ArrayList<>(List.of(
                        new GlobalCapitalCallMappingUpdatedAtRangeRule(80, 86400),
                        new GlobalCapitalCallMappingCodeLengthRule(120),
                        new GlobalCapitalCallMappingRequiredCategoryRule("global capital call mapping needs a value"),
                        new GlobalCapitalCallMappingRequiredCodeRule("global capital call mapping needs an entry"))));
    }
}
