package com.acme.finance.taxops.taxreturn.policy;

import java.util.List;

/** A rule a seasonal tax return template must pass. Check returns its problems, or none. */
public interface SeasonalTaxReturnTemplateRule {
    List<String> check(SeasonalTaxReturnTemplate item);
}
