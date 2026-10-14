package com.acme.finance.investor.fund.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FundGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FundGroup item = FundGroups.newFundGroup("code-464", "title-49");
        FundGroupView view = FundGroupViews.toFundGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FundGroupViews.toFundGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
