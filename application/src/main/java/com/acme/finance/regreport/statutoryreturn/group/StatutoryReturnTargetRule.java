package com.acme.finance.regreport.statutoryreturn.group;

import java.util.List;

/** A rule a statutory return target must pass. Check returns its problems, or none. */
public interface StatutoryReturnTargetRule {
    List<String> check(StatutoryReturnTarget item);
}
