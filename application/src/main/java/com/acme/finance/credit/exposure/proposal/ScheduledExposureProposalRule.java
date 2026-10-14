package com.acme.finance.credit.exposure.proposal;

import java.util.List;

/** A rule a scheduled exposure proposal must pass. Check returns its problems, or none. */
public interface ScheduledExposureProposalRule {
    List<String> check(ScheduledExposureProposal item);
}
