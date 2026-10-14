package com.acme.finance.leasing.amortization.snapshot;

import java.util.List;

/** A rule a amortization proposal must pass. Check returns its problems, or none. */
public interface AmortizationProposalRule {
    List<String> check(AmortizationProposal item);
}
