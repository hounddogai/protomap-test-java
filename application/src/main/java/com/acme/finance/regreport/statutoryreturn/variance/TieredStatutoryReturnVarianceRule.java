package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.List;

/** A rule a tiered statutory return variance must pass. Check returns its problems, or none. */
public interface TieredStatutoryReturnVarianceRule {
    List<String> check(TieredStatutoryReturnVariance item);
}
