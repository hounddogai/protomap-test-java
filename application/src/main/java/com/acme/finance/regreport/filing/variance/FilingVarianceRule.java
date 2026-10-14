package com.acme.finance.regreport.filing.variance;

import java.util.List;

/** A rule a filing variance must pass. Check returns its problems, or none. */
public interface FilingVarianceRule {
    List<String> check(FilingVariance item);
}
