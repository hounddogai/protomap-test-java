package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryAllocationExceptionRules {
    private PrimaryAllocationExceptionRules() {}

    public static PrimaryAllocationExceptionValidator defaultPrimaryAllocationExceptionValidator() {
        return new PrimaryAllocationExceptionValidator(
                new ArrayList<>(List.of(
                        new PrimaryAllocationExceptionRequiredNameRule("primary allocation exception needs an entry"),
                        new PrimaryAllocationExceptionAllowedSourceRule(new ArrayList<>()),
                        new PrimaryAllocationExceptionRequiredEntityCodeRule("primary allocation exception needs a value"),
                        new PrimaryAllocationExceptionRequiredSourceRule("primary allocation exception needs a value"))));
    }
}
