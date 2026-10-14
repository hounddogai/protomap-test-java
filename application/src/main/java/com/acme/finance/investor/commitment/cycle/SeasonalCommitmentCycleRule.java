package com.acme.finance.investor.commitment.cycle;

import java.util.List;

/** A rule a seasonal commitment cycle must pass. Check returns its problems, or none. */
public interface SeasonalCommitmentCycleRule {
    List<String> check(SeasonalCommitmentCycle item);
}
