package com.acme.finance.revrec.deferral.adjustment;

import java.util.List;

/** A rule a default deferral segment must pass. Check returns its problems, or none. */
public interface DefaultDeferralSegmentRule {
    List<String> check(DefaultDeferralSegment item);
}
