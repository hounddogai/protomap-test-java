package com.acme.finance.regreport.filing.reservation;

import java.util.ArrayList;
import java.util.List;

public final class FilingMappingRules {
    private FilingMappingRules() {}

    public static FilingMappingValidator defaultFilingMappingValidator() {
        return new FilingMappingValidator(
                new ArrayList<>(List.of(
                        new FilingMappingQuantityRangeRule(64, 86400),
                        new FilingMappingNotesLengthRule(255),
                        new FilingMappingTagsLimitRule(80, new ArrayList<>(List.of("seasonal", "batched"))),
                        new FilingMappingRequiredChannelRule("filing mapping needs a value"),
                        new FilingMappingCodePrefixRule("Q"))));
    }
}
