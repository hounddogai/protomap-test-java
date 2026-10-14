package com.acme.finance.revrec.deferral.review;

import java.util.List;

/** A rule a deferral mapping must pass. Check returns its problems, or none. */
public interface DeferralMappingRule {
    List<String> check(DeferralMapping item);
}
