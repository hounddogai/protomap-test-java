package com.acme.finance.credit.exposure.overrideitem;

import java.util.List;

/** A rule a exposure template must pass. Check returns its problems, or none. */
public interface ExposureTemplateRule {
    List<String> check(ExposureTemplate item);
}
