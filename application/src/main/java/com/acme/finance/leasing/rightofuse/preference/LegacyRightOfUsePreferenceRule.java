package com.acme.finance.leasing.rightofuse.preference;

import java.util.List;

/** A rule a legacy right of use preference must pass. Check returns its problems, or none. */
public interface LegacyRightOfUsePreferenceRule {
    List<String> check(LegacyRightOfUsePreference item);
}
