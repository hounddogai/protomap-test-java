package com.acme.finance.fpna.variance.request;

import java.util.List;

/** A rule a variance request must pass. Check returns its problems, or none. */
public interface VarianceRequestRule {
    List<String> check(VarianceRequest item);
}
