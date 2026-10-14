package com.acme.finance.cashmgmt.sweep.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SweepGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SweepGroup item = SweepGroups.newSweepGroup("code-440", "title-269");
        SweepGroupView view = SweepGroupViews.toSweepGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SweepGroupViews.toSweepGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
