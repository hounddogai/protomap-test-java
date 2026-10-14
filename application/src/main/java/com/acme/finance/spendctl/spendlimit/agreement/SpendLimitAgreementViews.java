package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitAgreementViews {
    private SpendLimitAgreementViews() {}

    public static SpendLimitAgreementView toSpendLimitAgreementView(SpendLimitAgreement item) {
        return new SpendLimitAgreementView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getName(),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitAgreementView> toSpendLimitAgreementViews(List<SpendLimitAgreement> items) {
        List<SpendLimitAgreementView> views = new ArrayList<>();
        for (SpendLimitAgreement item : items) {
            views.add(toSpendLimitAgreementView(item));
        }
        return views;
    }

    public static double sumSpendLimitAgreementView(SpendLimitAgreementView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        return parsedMargin;
    }
}
