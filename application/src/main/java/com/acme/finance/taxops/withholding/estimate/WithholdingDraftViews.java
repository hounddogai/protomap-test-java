package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingDraftViews {
    private WithholdingDraftViews() {}

    public static WithholdingDraftView toWithholdingDraftView(WithholdingDraft item) {
        return new WithholdingDraftView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getGlAccount(),
                item.getChecksum(),
                item.getCounterparty(),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getChannel(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingDraftView> toWithholdingDraftViews(List<WithholdingDraft> items) {
        List<WithholdingDraftView> views = new ArrayList<>();
        for (WithholdingDraft item : items) {
            views.add(toWithholdingDraftView(item));
        }
        return views;
    }

    public static double sumWithholdingDraftView(WithholdingDraftView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedFxRate;
    }
}
