package com.acme.finance.regreport.template.allocation;

import java.util.List;

/** A rule a template allocation must pass. Check returns its problems, or none. */
public interface TemplateAllocationRule {
    List<String> check(TemplateAllocation item);
}
