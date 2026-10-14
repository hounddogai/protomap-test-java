package com.acme.finance.investor.fund.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundDraftViews {
    private FundDraftViews() {}

    public static FundDraftView toFundDraftView(FundDraft item) {
        return new FundDraftView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Text.truncate(item.getLedgerCode(), 64),
                Text.truncate(item.getRegion(), 64),
                Text.truncate(item.getChannel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundDraftView> toFundDraftViews(List<FundDraft> items) {
        List<FundDraftView> views = new ArrayList<>();
        for (FundDraft item : items) {
            views.add(toFundDraftView(item));
        }
        return views;
    }

    public static double sumFundDraftView(FundDraftView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
