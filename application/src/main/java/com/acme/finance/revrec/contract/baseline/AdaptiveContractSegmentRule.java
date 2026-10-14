package com.acme.finance.revrec.contract.baseline;

import java.util.List;

/** A rule a adaptive contract segment must pass. Check returns its problems, or none. */
public interface AdaptiveContractSegmentRule {
    List<String> check(AdaptiveContractSegment item);
}
