package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;

public final class FilingDigestRules {
    private FilingDigestRules() {}

    public static FilingDigestValidator defaultFilingDigestValidator() {
        return new FilingDigestValidator(
                new ArrayList<>(List.of(
                        new FilingDigestRequiredChannelRule("filing digest needs an entry"),
                        new FilingDigestRequiredCodeRule("filing digest needs a value"),
                        new FilingDigestChannelLengthRule(16))));
    }
}
