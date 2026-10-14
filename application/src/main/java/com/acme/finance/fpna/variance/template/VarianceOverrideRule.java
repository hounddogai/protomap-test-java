package com.acme.finance.fpna.variance.template;

import java.util.List;

/** A rule a variance override must pass. Check returns its problems, or none. */
public interface VarianceOverrideRule {
    List<String> check(VarianceOverride item);
}
