package com.acme.finance.revrec.deferral.slot;

import java.util.List;

/** A rule a deferral override must pass. Check returns its problems, or none. */
public interface DeferralOverrideRule {
    List<String> check(DeferralOverride item);
}
