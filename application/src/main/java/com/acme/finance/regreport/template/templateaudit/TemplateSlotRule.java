package com.acme.finance.regreport.template.templateaudit;

import java.util.List;

/** A rule a template slot must pass. Check returns its problems, or none. */
public interface TemplateSlotRule {
    List<String> check(TemplateSlot item);
}
