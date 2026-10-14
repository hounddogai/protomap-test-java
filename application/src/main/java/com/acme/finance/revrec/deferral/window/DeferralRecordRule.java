package com.acme.finance.revrec.deferral.window;

import java.util.List;

/** A rule a deferral record must pass. Check returns its problems, or none. */
public interface DeferralRecordRule {
    List<String> check(DeferralRecord item);
}
