package com.acme.finance.revrec.deferral.assignment;

import java.util.List;

/** A rule a deferral score must pass. Check returns its problems, or none. */
public interface DeferralScoreRule {
    List<String> check(DeferralScore item);
}
