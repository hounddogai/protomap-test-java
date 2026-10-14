package com.acme.finance.credit.exposure.proposal;

import java.util.List;

/** A rule a exposure proposal must pass. Check returns its problems, or none. */
public interface ExposureProposalRule {
    List<String> check(ExposureProposal item);
}
