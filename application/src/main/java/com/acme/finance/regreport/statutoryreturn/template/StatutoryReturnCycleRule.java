package com.acme.finance.regreport.statutoryreturn.template;

import java.util.List;

/** A rule a statutory return cycle must pass. Check returns its problems, or none. */
public interface StatutoryReturnCycleRule {
    List<String> check(StatutoryReturnCycle item);
}
