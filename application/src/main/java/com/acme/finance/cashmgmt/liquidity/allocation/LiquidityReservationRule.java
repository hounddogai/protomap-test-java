package com.acme.finance.cashmgmt.liquidity.allocation;

import java.util.List;

/** A rule a liquidity reservation must pass. Check returns its problems, or none. */
public interface LiquidityReservationRule {
    List<String> check(LiquidityReservation item);
}
