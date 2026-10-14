package com.acme.finance.investor.fund.estimate;

import java.util.List;

/** A rule a fund draft must pass. Check returns its problems, or none. */
public interface FundDraftRule {
    List<String> check(FundDraft item);
}
