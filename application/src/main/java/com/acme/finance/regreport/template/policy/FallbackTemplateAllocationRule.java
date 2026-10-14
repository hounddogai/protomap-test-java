package com.acme.finance.regreport.template.policy;

import java.util.List;

/** A rule a fallback template allocation must pass. Check returns its problems, or none. */
public interface FallbackTemplateAllocationRule {
    List<String> check(FallbackTemplateAllocation item);
}
