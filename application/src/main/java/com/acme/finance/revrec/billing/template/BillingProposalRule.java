package com.acme.finance.revrec.billing.template;

import java.util.List;

/** A rule a billing proposal must pass. Check returns its problems, or none. */
public interface BillingProposalRule {
    List<String> check(BillingProposal item);
}
