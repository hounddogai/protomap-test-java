package com.acme.finance.credit.exposure.policy;

import java.util.List;

/** A rule a weighted exposure template must pass. Check returns its problems, or none. */
public interface WeightedExposureTemplateRule {
    List<String> check(WeightedExposureTemplate item);
}
