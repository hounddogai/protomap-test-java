package com.acme.finance.taxops.provision.provisionsummary;

import java.util.List;

/** A rule a seasonal provision profile must pass. Check returns its problems, or none. */
public interface SeasonalProvisionProfileRule {
    List<String> check(SeasonalProvisionProfile item);
}
