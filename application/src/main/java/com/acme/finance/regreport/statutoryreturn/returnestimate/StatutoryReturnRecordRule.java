package com.acme.finance.regreport.statutoryreturn.returnestimate;

import java.util.List;

/** A rule a statutory return record must pass. Check returns its problems, or none. */
public interface StatutoryReturnRecordRule {
    List<String> check(StatutoryReturnRecord item);
}
