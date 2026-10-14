package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalBankStatementPreferenceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalBankStatementPreference item = SeasonalBankStatementPreferences.newSeasonalBankStatementPreference("code-925", "title-191");
        SeasonalBankStatementPreferenceView view = SeasonalBankStatementPreferenceViews.toSeasonalBankStatementPreferenceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalBankStatementPreferenceViews.toSeasonalBankStatementPreferenceViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
