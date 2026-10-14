package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.List;

/** A rule a manual limit breach proposal must pass. Check returns its problems, or none. */
public interface ManualLimitBreachProposalRule {
    List<String> check(ManualLimitBreachProposal item);
}
