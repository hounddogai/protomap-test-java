package com.acme.finance.revrec.deferral.baseline;

import java.util.List;

/** A rule a deferral baseline must pass. Check returns its problems, or none. */
public interface DeferralBaselineRule {
    List<String> check(DeferralBaseline item);
}
