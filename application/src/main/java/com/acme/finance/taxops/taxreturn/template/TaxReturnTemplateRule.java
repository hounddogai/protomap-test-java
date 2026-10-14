package com.acme.finance.taxops.taxreturn.template;

import java.util.List;

/** A rule a tax return template must pass. Check returns its problems, or none. */
public interface TaxReturnTemplateRule {
    List<String> check(TaxReturnTemplate item);
}
