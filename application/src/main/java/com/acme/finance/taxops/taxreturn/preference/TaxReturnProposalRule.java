package com.acme.finance.taxops.taxreturn.preference;

import java.util.List;

/** A rule a tax return proposal must pass. Check returns its problems, or none. */
public interface TaxReturnProposalRule {
    List<String> check(TaxReturnProposal item);
}
