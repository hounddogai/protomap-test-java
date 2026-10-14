package com.acme.finance.regreport.statutoryreturn.group;

import java.util.List;

/** A rule a statutory return group must pass. Check returns its problems, or none. */
public interface StatutoryReturnGroupRule {
    List<String> check(StatutoryReturnGroup item);
}
