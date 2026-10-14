package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalApprovalChainPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalApprovalChainPreference item = GlobalApprovalChainPreferences.newGlobalApprovalChainPreference("code-24", "name-752");
        GlobalApprovalChainPreferenceView view = GlobalApprovalChainPreferenceViews.toGlobalApprovalChainPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalApprovalChainPreferenceViews.toGlobalApprovalChainPreferenceViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
