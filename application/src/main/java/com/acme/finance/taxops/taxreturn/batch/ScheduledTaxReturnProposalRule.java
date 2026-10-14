package com.acme.finance.taxops.taxreturn.batch;

import java.util.List;

/** A rule a scheduled tax return proposal must pass. Check returns its problems, or none. */
public interface ScheduledTaxReturnProposalRule {
    List<String> check(ScheduledTaxReturnProposal item);
}
