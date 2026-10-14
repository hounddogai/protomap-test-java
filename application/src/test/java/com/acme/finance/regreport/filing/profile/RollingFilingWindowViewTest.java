package com.acme.finance.regreport.filing.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingFilingWindowViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingFilingWindow item = RollingFilingWindows.newRollingFilingWindow("code-826", "name-178");
        RollingFilingWindowView view = RollingFilingWindowViews.toRollingFilingWindowView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingFilingWindowViews.toRollingFilingWindowViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
