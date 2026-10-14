package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseScoreViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseScore item = LeaseScores.newLeaseScore("code-619", "name-590");
        LeaseScoreView view = LeaseScoreViews.toLeaseScoreView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseScoreViews.toLeaseScoreViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
