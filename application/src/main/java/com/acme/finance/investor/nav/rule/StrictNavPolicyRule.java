package com.acme.finance.investor.nav.rule;

import java.util.List;

/** A rule a strict nav policy must pass. Check returns its problems, or none. */
public interface StrictNavPolicyRule {
    List<String> check(StrictNavPolicy item);
}
