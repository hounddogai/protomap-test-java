package com.acme.finance.fpna.scenario.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScenarioNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScenarioNotice item = ScenarioNotices.newScenarioNotice("code-708", "label-375");
        ScenarioNoticeView view = ScenarioNoticeViews.toScenarioNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScenarioNoticeViews.toScenarioNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
