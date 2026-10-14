package com.acme.finance.investor.nav.claim;

import java.util.ArrayList;
import java.util.List;

public final class TieredNavProposalRules {
    private TieredNavProposalRules() {}

    public static TieredNavProposalValidator defaultTieredNavProposalValidator() {
        return new TieredNavProposalValidator(
                new ArrayList<>(List.of(
                        new TieredNavProposalAllowedNameRule(new ArrayList<>(List.of("weighted", "fallback", "adaptive"))),
                        new TieredNavProposalNameLengthRule(255),
                        new TieredNavProposalCodeLengthRule(1000))));
    }
}
