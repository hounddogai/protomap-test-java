package com.acme.finance.revrec.contract.segment;

import java.util.List;

/** A rule a lenient contract segment must pass. Check returns its problems, or none. */
public interface LenientContractSegmentRule {
    List<String> check(LenientContractSegment item);
}
