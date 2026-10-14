package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.List;

/** A rule a statutory return profile must pass. Check returns its problems, or none. */
public interface StatutoryReturnProfileRule {
    List<String> check(StatutoryReturnProfile item);
}
