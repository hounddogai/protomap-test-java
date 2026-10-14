package com.acme.finance.regreport.template.templatenotice;

import java.util.List;

/** A rule a template agreement must pass. Check returns its problems, or none. */
public interface TemplateAgreementRule {
    List<String> check(TemplateAgreement item);
}
