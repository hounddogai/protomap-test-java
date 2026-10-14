package com.acme.finance.regreport.template.draft;

import java.util.List;

/** A rule a fallback template record must pass. Check returns its problems, or none. */
public interface FallbackTemplateRecordRule {
    List<String> check(FallbackTemplateRecord item);
}
