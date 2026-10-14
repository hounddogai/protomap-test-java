package com.acme.finance.regreport.statutoryreturn.score;

import java.util.List;

/** A rule a primary statutory return variance must pass. Check returns its problems, or none. */
public interface PrimaryStatutoryReturnVarianceRule {
    List<String> check(PrimaryStatutoryReturnVariance item);
}
