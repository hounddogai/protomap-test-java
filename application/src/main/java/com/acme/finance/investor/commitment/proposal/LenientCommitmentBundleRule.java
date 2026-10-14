package com.acme.finance.investor.commitment.proposal;

import java.util.List;

/** A rule a lenient commitment bundle must pass. Check returns its problems, or none. */
public interface LenientCommitmentBundleRule {
    List<String> check(LenientCommitmentBundle item);
}
