package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.List;

/** A rule a legacy statutory return entry must pass. Check returns its problems, or none. */
public interface LegacyStatutoryReturnEntryRule {
    List<String> check(LegacyStatutoryReturnEntry item);
}
