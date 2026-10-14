package com.acme.finance.taxops.withholding.template;

import java.util.List;

/** A rule a withholding template must pass. Check returns its problems, or none. */
public interface WithholdingTemplateRule {
    List<String> check(WithholdingTemplate item);
}
