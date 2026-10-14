package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingScenarioNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingScenarioNotice item = RollingScenarioNotices.newRollingScenarioNotice("code-782", "name-778");
        RollingScenarioNoticeView view = RollingScenarioNoticeViews.toRollingScenarioNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingScenarioNoticeViews.toRollingScenarioNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
