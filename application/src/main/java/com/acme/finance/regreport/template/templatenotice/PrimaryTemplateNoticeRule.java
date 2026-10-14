package com.acme.finance.regreport.template.templatenotice;

import java.util.List;

/** A rule a primary template notice must pass. Check returns its problems, or none. */
public interface PrimaryTemplateNoticeRule {
    List<String> check(PrimaryTemplateNotice item);
}
