package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackBankStatementDraftViews {
    private FallbackBankStatementDraftViews() {}

    public static FallbackBankStatementDraftView toFallbackBankStatementDraftView(FallbackBankStatementDraft item) {
        return new FallbackBankStatementDraftView(
                item.getCode(),
                item.getLabel(),
                item.getExternalRef(),
                Text.truncate(item.getCategory(), 40),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackBankStatementDraftView> toFallbackBankStatementDraftViews(List<FallbackBankStatementDraft> items) {
        List<FallbackBankStatementDraftView> views = new ArrayList<>();
        for (FallbackBankStatementDraft item : items) {
            views.add(toFallbackBankStatementDraftView(item));
        }
        return views;
    }

    public static double sumFallbackBankStatementDraftView(FallbackBankStatementDraftView view) {
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedAmount;
    }
}
