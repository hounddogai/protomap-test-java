package com.acme.finance.fpna.driver.driveroverride;

import java.util.List;

/** A rule a tiered driver override must pass. Check returns its problems, or none. */
public interface TieredDriverOverrideRule {
    List<String> check(TieredDriverOverride item);
}
