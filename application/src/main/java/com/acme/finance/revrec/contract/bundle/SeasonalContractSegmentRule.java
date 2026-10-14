package com.acme.finance.revrec.contract.bundle;

import java.util.List;

/** A rule a seasonal contract segment must pass. Check returns its problems, or none. */
public interface SeasonalContractSegmentRule {
    List<String> check(SeasonalContractSegment item);
}
