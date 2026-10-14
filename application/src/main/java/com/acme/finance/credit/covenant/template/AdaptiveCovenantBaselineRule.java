package com.acme.finance.credit.covenant.template;

import java.util.List;

/** A rule a adaptive covenant baseline must pass. Check returns its problems, or none. */
public interface AdaptiveCovenantBaselineRule {
    List<String> check(AdaptiveCovenantBaseline item);
}
