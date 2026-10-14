package com.acme.finance.investor.fund.tier;

import java.util.List;

/** A rule a fund manifest must pass. Check returns its problems, or none. */
public interface FundManifestRule {
    List<String> check(FundManifest item);
}
