package com.acme.finance.leasing.remeasurement.adjustment;

import java.util.List;

/** A rule a pending remeasurement proposal must pass. Check returns its problems, or none. */
public interface PendingRemeasurementProposalRule {
    List<String> check(PendingRemeasurementProposal item);
}
