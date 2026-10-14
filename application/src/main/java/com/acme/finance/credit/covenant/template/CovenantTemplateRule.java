package com.acme.finance.credit.covenant.template;

import java.util.List;

/** A rule a covenant template must pass. Check returns its problems, or none. */
public interface CovenantTemplateRule {
    List<String> check(CovenantTemplate item);
}
