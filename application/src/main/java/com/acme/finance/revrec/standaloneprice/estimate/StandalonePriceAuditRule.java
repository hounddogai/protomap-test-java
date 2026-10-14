package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.List;

/** A rule a standalone price audit must pass. Check returns its problems, or none. */
public interface StandalonePriceAuditRule {
    List<String> check(StandalonePriceAudit item);
}
