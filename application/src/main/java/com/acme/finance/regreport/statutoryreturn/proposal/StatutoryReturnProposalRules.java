package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnProposalRules {
    private StatutoryReturnProposalRules() {}

    public static StatutoryReturnProposalValidator defaultStatutoryReturnProposalValidator() {
        return new StatutoryReturnProposalValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnProposalCodePrefixRule("X"),
                        new StatutoryReturnProposalCodeLengthRule(86400),
                        new StatutoryReturnProposalSourceLengthRule(86400))));
    }
}
