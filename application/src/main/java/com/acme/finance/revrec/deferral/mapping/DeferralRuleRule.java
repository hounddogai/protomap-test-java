package com.acme.finance.revrec.deferral.mapping;

import java.util.List;

/** A rule a deferral rule must pass. Check returns its problems, or none. */
public interface DeferralRuleRule {
    List<String> check(DeferralRule item);
}
