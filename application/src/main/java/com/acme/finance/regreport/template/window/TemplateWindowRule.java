package com.acme.finance.regreport.template.window;

import java.util.List;

/** A rule a template window must pass. Check returns its problems, or none. */
public interface TemplateWindowRule {
    List<String> check(TemplateWindow item);
}
