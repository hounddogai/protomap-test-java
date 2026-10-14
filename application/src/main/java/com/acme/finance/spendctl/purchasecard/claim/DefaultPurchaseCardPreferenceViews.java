package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultPurchaseCardPreferenceViews {
    private DefaultPurchaseCardPreferenceViews() {}

    public static DefaultPurchaseCardPreferenceView toDefaultPurchaseCardPreferenceView(DefaultPurchaseCardPreference item) {
        return new DefaultPurchaseCardPreferenceView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getEntityCode(), 64),
                Integer.toString(item.getSequence()),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultPurchaseCardPreferenceView> toDefaultPurchaseCardPreferenceViews(List<DefaultPurchaseCardPreference> items) {
        List<DefaultPurchaseCardPreferenceView> views = new ArrayList<>();
        for (DefaultPurchaseCardPreference item : items) {
            views.add(toDefaultPurchaseCardPreferenceView(item));
        }
        return views;
    }

    public static double sumDefaultPurchaseCardPreferenceView(DefaultPurchaseCardPreferenceView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return (double) parsedSequence;
    }
}
