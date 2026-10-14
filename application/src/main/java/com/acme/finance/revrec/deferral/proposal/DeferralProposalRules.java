package com.acme.finance.revrec.deferral.proposal;

import java.util.ArrayList;
import java.util.List;

public final class DeferralProposalRules {
    private DeferralProposalRules() {}

    public static DeferralProposalValidator defaultDeferralProposalValidator() {
        return new DeferralProposalValidator(
                new ArrayList<>(List.of(
                        new DeferralProposalLedgerCodeLengthRule(32),
                        new DeferralProposalChannelLengthRule(3600),
                        new DeferralProposalRequiredCodeRule("deferral proposal needs a value"),
                        new DeferralProposalCodePrefixRule("OPS"),
                        new DeferralProposalCodeLengthRule(1000))));
    }
}
