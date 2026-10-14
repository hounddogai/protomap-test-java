package com.acme.finance.revrec.deferral.audit;

import java.util.List;

/** A rule a global deferral score must pass. Check returns its problems, or none. */
public interface GlobalDeferralScoreRule {
    List<String> check(GlobalDeferralScore item);
}
