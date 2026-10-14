package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyBankStatementPolicyViews {
    private LegacyBankStatementPolicyViews() {}

    public static LegacyBankStatementPolicyView toLegacyBankStatementPolicyView(LegacyBankStatementPolicy item) {
        return new LegacyBankStatementPolicyView(
                item.getCode(),
                item.getLabel(),
                item.getSegment(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Text.truncate(item.getCostCenter(), 120),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getSummary(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyBankStatementPolicyView> toLegacyBankStatementPolicyViews(List<LegacyBankStatementPolicy> items) {
        List<LegacyBankStatementPolicyView> views = new ArrayList<>();
        for (LegacyBankStatementPolicy item : items) {
            views.add(toLegacyBankStatementPolicyView(item));
        }
        return views;
    }

    public static double sumLegacyBankStatementPolicyView(LegacyBankStatementPolicyView view) {
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return parsedMaximum + parsedWeight + (double) parsedBatchSize;
    }
}
