package com.acme.finance.revrec.deferral.rollup;

import java.util.List;

/** A rule a capped deferral template must pass. Check returns its problems, or none. */
public interface CappedDeferralTemplateRule {
    List<String> check(CappedDeferralTemplate item);
}
