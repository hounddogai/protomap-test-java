package com.acme.finance.revrec.deferral.mapping;

import java.util.List;

/** A rule a adaptive deferral mapping must pass. Check returns its problems, or none. */
public interface AdaptiveDeferralMappingRule {
    List<String> check(AdaptiveDeferralMapping item);
}
