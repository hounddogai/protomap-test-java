package com.acme.finance.investor.nav.template;

import java.util.List;

/** A rule a nav draft must pass. Check returns its problems, or none. */
public interface NavDraftRule {
    List<String> check(NavDraft item);
}
