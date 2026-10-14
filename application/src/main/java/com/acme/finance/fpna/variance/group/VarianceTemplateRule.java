package com.acme.finance.fpna.variance.group;

import java.util.List;

/** A rule a variance template must pass. Check returns its problems, or none. */
public interface VarianceTemplateRule {
    List<String> check(VarianceTemplate item);
}
