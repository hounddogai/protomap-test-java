package com.acme.finance.leasing.renewal.exception;

import java.util.ArrayList;
import java.util.List;

public final class RenewalExceptionRules {
    private RenewalExceptionRules() {}

    public static RenewalExceptionValidator defaultRenewalExceptionValidator() {
        return new RenewalExceptionValidator(
                new ArrayList<>(List.of(
                        new RenewalExceptionTagsLimitRule(64, new ArrayList<>()),
                        new RenewalExceptionCodePrefixRule("REF"),
                        new RenewalExceptionRequiredTitleRule("renewal exception needs this field"),
                        new RenewalExceptionRequiredCodeRule("renewal exception needs an entry"))));
    }
}
