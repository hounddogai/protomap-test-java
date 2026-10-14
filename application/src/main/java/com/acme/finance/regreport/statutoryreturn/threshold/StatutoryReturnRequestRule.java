package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.List;

/** A rule a statutory return request must pass. Check returns its problems, or none. */
public interface StatutoryReturnRequestRule {
    List<String> check(StatutoryReturnRequest item);
}
