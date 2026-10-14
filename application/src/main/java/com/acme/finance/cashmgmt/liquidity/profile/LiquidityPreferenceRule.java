package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.List;

/** A rule a liquidity preference must pass. Check returns its problems, or none. */
public interface LiquidityPreferenceRule {
    List<String> check(LiquidityPreference item);
}
