package com.acme.finance.spendctl.policybreach.breachforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachNoticeViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachNotice item = PolicyBreachNotices.newPolicyBreachNotice("code-391", "title-620");
        PolicyBreachNoticeView view = PolicyBreachNoticeViews.toPolicyBreachNoticeView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachNoticeViews.toPolicyBreachNoticeViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
