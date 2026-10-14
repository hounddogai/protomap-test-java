package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyBankStatementRuleViews {
    private LegacyBankStatementRuleViews() {}

    public static LegacyBankStatementRuleView toLegacyBankStatementRuleView(LegacyBankStatementRule item) {
        return new LegacyBankStatementRuleView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getChannel(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyBankStatementRuleView> toLegacyBankStatementRuleViews(List<LegacyBankStatementRule> items) {
        List<LegacyBankStatementRuleView> views = new ArrayList<>();
        for (LegacyBankStatementRule item : items) {
            views.add(toLegacyBankStatementRuleView(item));
        }
        return views;
    }

    public static double sumLegacyBankStatementRuleView(LegacyBankStatementRuleView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedVersion = Integer.parseInt(view.versionText());
        return parsedExposure + parsedCost + (double) parsedVersion;
    }
}
