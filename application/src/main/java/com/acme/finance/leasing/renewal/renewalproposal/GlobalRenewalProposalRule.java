package com.acme.finance.leasing.renewal.renewalproposal;

import java.util.List;

/** A rule a global renewal proposal must pass. Check returns its problems, or none. */
public interface GlobalRenewalProposalRule {
    List<String> check(GlobalRenewalProposal item);
}
