package com.acme.finance.leasing.rightofuse.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RightOfUsePreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RightOfUsePreference item = RightOfUsePreferences.newRightOfUsePreference("code-406", "name-603");
        RightOfUsePreferenceView view = RightOfUsePreferenceViews.toRightOfUsePreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RightOfUsePreferenceViews.toRightOfUsePreferenceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
