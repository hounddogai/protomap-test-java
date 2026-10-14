package com.acme.finance.regreport.statutoryreturn.threshold;

import java.util.List;

/** A rule a capped statutory return variance must pass. Check returns its problems, or none. */
public interface CappedStatutoryReturnVarianceRule {
    List<String> check(CappedStatutoryReturnVariance item);
}
