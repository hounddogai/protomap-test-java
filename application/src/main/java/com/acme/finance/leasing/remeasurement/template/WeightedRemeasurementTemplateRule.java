package com.acme.finance.leasing.remeasurement.template;

import java.util.List;

/** A rule a weighted remeasurement template must pass. Check returns its problems, or none. */
public interface WeightedRemeasurementTemplateRule {
    List<String> check(WeightedRemeasurementTemplate item);
}
