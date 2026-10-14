package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultBankStatementDraftViews {
    private DefaultBankStatementDraftViews() {}

    public static DefaultBankStatementDraftView toDefaultBankStatementDraftView(DefaultBankStatementDraft item) {
        return new DefaultBankStatementDraftView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getGlAccount(), 40),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultBankStatementDraftView> toDefaultBankStatementDraftViews(List<DefaultBankStatementDraft> items) {
        List<DefaultBankStatementDraftView> views = new ArrayList<>();
        for (DefaultBankStatementDraft item : items) {
            views.add(toDefaultBankStatementDraftView(item));
        }
        return views;
    }

    public static double sumDefaultBankStatementDraftView(DefaultBankStatementDraftView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        return parsedRate;
    }
}
