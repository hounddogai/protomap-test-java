package com.acme.finance.revrec.deferral.overrideitem;

import java.util.List;

/** A rule a manual deferral claim must pass. Check returns its problems, or none. */
public interface ManualDeferralClaimRule {
    List<String> check(ManualDeferralClaim item);
}
