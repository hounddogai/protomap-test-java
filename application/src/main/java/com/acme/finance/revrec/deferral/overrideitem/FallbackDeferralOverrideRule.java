package com.acme.finance.revrec.deferral.overrideitem;

import java.util.List;

/** A rule a fallback deferral override must pass. Check returns its problems, or none. */
public interface FallbackDeferralOverrideRule {
    List<String> check(FallbackDeferralOverride item);
}
