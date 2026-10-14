package com.acme.finance.leasing.remeasurement.proposal;

import java.util.List;

/** A rule a remeasurement template must pass. Check returns its problems, or none. */
public interface RemeasurementTemplateRule {
    List<String> check(RemeasurementTemplate item);
}
