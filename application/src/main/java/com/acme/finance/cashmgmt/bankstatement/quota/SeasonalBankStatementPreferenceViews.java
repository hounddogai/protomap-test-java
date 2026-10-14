package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalBankStatementPreferenceViews {
    private SeasonalBankStatementPreferenceViews() {}

    public static SeasonalBankStatementPreferenceView toSeasonalBankStatementPreferenceView(SeasonalBankStatementPreference item) {
        return new SeasonalBankStatementPreferenceView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getLedgerCode(), 40),
                item.getLabel(),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalBankStatementPreferenceView> toSeasonalBankStatementPreferenceViews(List<SeasonalBankStatementPreference> items) {
        List<SeasonalBankStatementPreferenceView> views = new ArrayList<>();
        for (SeasonalBankStatementPreference item : items) {
            views.add(toSeasonalBankStatementPreferenceView(item));
        }
        return views;
    }

    public static double sumSeasonalBankStatementPreferenceView(SeasonalBankStatementPreferenceView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        return (double) parsedLimit;
    }
}
