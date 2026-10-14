package com.acme.finance.revrec.deferral.proposal;

import java.util.List;

/** A rule a deferral proposal must pass. Check returns its problems, or none. */
public interface DeferralProposalRule {
    List<String> check(DeferralProposal item);
}
