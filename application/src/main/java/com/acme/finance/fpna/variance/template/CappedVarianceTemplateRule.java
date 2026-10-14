package com.acme.finance.fpna.variance.template;

import java.util.List;

/** A rule a capped variance template must pass. Check returns its problems, or none. */
public interface CappedVarianceTemplateRule {
    List<String> check(CappedVarianceTemplate item);
}
