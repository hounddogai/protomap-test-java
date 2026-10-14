package com.acme.finance.regreport.statutoryreturn.notice;

import java.util.List;

/** A rule a statutory return entry must pass. Check returns its problems, or none. */
public interface StatutoryReturnEntryRule {
    List<String> check(StatutoryReturnEntry item);
}
