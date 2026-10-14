package com.acme.finance.investor.nav.preference;

import java.util.List;

/** A rule a regional nav policy must pass. Check returns its problems, or none. */
public interface RegionalNavPolicyRule {
    List<String> check(RegionalNavPolicy item);
}
