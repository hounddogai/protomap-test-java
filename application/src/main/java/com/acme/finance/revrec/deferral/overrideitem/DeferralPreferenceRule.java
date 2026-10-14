package com.acme.finance.revrec.deferral.overrideitem;

import java.util.List;

/** A rule a deferral preference must pass. Check returns its problems, or none. */
public interface DeferralPreferenceRule {
    List<String> check(DeferralPreference item);
}
