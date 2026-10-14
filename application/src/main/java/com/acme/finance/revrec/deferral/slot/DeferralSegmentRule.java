package com.acme.finance.revrec.deferral.slot;

import java.util.List;

/** A rule a deferral segment must pass. Check returns its problems, or none. */
public interface DeferralSegmentRule {
    List<String> check(DeferralSegment item);
}
