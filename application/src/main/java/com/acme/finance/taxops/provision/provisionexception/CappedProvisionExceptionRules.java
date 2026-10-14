package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public final class CappedProvisionExceptionRules {
    private CappedProvisionExceptionRules() {}

    public static CappedProvisionExceptionValidator defaultCappedProvisionExceptionValidator() {
        return new CappedProvisionExceptionValidator(
                new ArrayList<>(List.of(
                        new CappedProvisionExceptionArchivedGuardRule(1.5),
                        new CappedProvisionExceptionAllowedSegmentRule(new ArrayList<>(List.of("weighted"))),
                        new CappedProvisionExceptionRequiredTitleRule("capped provision exception needs a value"),
                        new CappedProvisionExceptionCodeLengthRule(255),
                        new CappedProvisionExceptionTitleLengthRule(86400),
                        new CappedProvisionExceptionRequiredCodeRule("capped provision exception needs a value"))));
    }
}
