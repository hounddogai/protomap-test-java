package com.acme.finance.credit.creditline.profile;

import java.util.List;

/** A rule a fallback credit line profile must pass. Check returns its problems, or none. */
public interface FallbackCreditLineProfileRule {
    List<String> check(FallbackCreditLineProfile item);
}
