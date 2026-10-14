package com.acme.finance.investor.capitalcall.template;

import java.util.List;

/** A rule a seasonal capital call template must pass. Check returns its problems, or none. */
public interface SeasonalCapitalCallTemplateRule {
    List<String> check(SeasonalCapitalCallTemplate item);
}
