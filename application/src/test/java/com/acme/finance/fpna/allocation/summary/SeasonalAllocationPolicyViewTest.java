package com.acme.finance.fpna.allocation.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalAllocationPolicyViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalAllocationPolicy item = SeasonalAllocationPolicies.newSeasonalAllocationPolicy("code-942", "name-555");
        SeasonalAllocationPolicyView view = SeasonalAllocationPolicyViews.toSeasonalAllocationPolicyView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalAllocationPolicyViews.toSeasonalAllocationPolicyViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
