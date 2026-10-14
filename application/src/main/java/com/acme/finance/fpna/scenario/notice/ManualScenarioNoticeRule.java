package com.acme.finance.fpna.scenario.notice;

import java.util.List;

/** A rule a manual scenario notice must pass. Check returns its problems, or none. */
public interface ManualScenarioNoticeRule {
    List<String> check(ManualScenarioNotice item);
}
