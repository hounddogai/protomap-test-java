package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.List;

/** A rule a capped renewal draft must pass. Check returns its problems, or none. */
public interface CappedRenewalDraftRule {
    List<String> check(CappedRenewalDraft item);
}
