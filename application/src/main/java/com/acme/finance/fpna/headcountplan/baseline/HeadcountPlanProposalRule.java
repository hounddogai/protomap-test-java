package com.acme.finance.fpna.headcountplan.baseline;

import java.util.List;

/** A rule a headcount plan proposal must pass. Check returns its problems, or none. */
public interface HeadcountPlanProposalRule {
    List<String> check(HeadcountPlanProposal item);
}
