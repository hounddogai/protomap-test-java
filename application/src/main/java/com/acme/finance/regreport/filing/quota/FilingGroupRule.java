package com.acme.finance.regreport.filing.quota;

import java.util.List;

/** A rule a filing group must pass. Check returns its problems, or none. */
public interface FilingGroupRule {
    List<String> check(FilingGroup item);
}
