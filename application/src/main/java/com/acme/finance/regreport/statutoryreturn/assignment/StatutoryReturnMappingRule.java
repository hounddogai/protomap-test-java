package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.List;

/** A rule a statutory return mapping must pass. Check returns its problems, or none. */
public interface StatutoryReturnMappingRule {
    List<String> check(StatutoryReturnMapping item);
}
