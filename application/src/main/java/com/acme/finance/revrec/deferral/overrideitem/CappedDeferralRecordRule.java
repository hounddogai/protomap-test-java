package com.acme.finance.revrec.deferral.overrideitem;

import java.util.List;

/** A rule a capped deferral record must pass. Check returns its problems, or none. */
public interface CappedDeferralRecordRule {
    List<String> check(CappedDeferralRecord item);
}
