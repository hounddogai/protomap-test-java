package com.acme.finance.cashmgmt.forecast.policy;

import java.util.List;

/** A rule a forecast proposal must pass. Check returns its problems, or none. */
public interface ForecastProposalRule {
    List<String> check(ForecastProposal item);
}
