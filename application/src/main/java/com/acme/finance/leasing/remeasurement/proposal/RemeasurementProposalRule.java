package com.acme.finance.leasing.remeasurement.proposal;

import java.util.List;

/** A rule a remeasurement proposal must pass. Check returns its problems, or none. */
public interface RemeasurementProposalRule {
    List<String> check(RemeasurementProposal item);
}
