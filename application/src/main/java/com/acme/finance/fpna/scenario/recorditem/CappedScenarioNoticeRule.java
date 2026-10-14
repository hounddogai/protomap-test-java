package com.acme.finance.fpna.scenario.recorditem;

import java.util.List;

/** A rule a capped scenario notice must pass. Check returns its problems, or none. */
public interface CappedScenarioNoticeRule {
    List<String> check(CappedScenarioNotice item);
}
