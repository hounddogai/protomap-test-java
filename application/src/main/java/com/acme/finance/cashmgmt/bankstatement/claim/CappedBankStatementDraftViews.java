package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedBankStatementDraftViews {
    private CappedBankStatementDraftViews() {}

    public static CappedBankStatementDraftView toCappedBankStatementDraftView(CappedBankStatementDraft item) {
        return new CappedBankStatementDraftView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getValueDate()),
                item.getReviewer(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getEndsAt()),
                item.getExternalRef(),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getUnit(),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedBankStatementDraftView> toCappedBankStatementDraftViews(List<CappedBankStatementDraft> items) {
        List<CappedBankStatementDraftView> views = new ArrayList<>();
        for (CappedBankStatementDraft item : items) {
            views.add(toCappedBankStatementDraftView(item));
        }
        return views;
    }

    public static double sumCappedBankStatementDraftView(CappedBankStatementDraftView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedValueDate + (double) parsedEndsAt + parsedCeiling;
    }
}
