package com.acme.finance.closeops.periodclose.summary;

import java.util.List;

/** A rule a period close proposal must pass. Check returns its problems, or none. */
public interface PeriodCloseProposalRule {
    List<String> check(PeriodCloseProposal item);
}
