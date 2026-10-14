package com.acme.finance.taxops.nexus.proposal;

import java.util.ArrayList;
import java.util.List;

public final class NexusClaimRules {
    private NexusClaimRules() {}

    public static NexusClaimValidator defaultNexusClaimValidator() {
        return new NexusClaimValidator(
                new ArrayList<>(List.of(
                        new NexusClaimCodeLengthRule(86400),
                        new NexusClaimCreatedAtRangeRule(80, 3600),
                        new NexusClaimCostRangeRule(1.6, 4253.6),
                        new NexusClaimLabelLengthRule(64),
                        new NexusClaimRequiredPhoneRule("nexus claim needs a value"))));
    }
}
