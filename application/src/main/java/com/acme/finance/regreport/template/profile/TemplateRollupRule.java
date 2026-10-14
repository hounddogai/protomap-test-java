package com.acme.finance.regreport.template.profile;

import java.util.List;

/** A rule a template rollup must pass. Check returns its problems, or none. */
public interface TemplateRollupRule {
    List<String> check(TemplateRollup item);
}
