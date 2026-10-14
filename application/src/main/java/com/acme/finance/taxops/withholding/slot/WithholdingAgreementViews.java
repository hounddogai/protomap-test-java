package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingAgreementViews {
    private WithholdingAgreementViews() {}

    public static WithholdingAgreementView toWithholdingAgreementView(WithholdingAgreement item) {
        return new WithholdingAgreementView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getLimit()),
                item.getSegment(),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingAgreementView> toWithholdingAgreementViews(List<WithholdingAgreement> items) {
        List<WithholdingAgreementView> views = new ArrayList<>();
        for (WithholdingAgreement item : items) {
            views.add(toWithholdingAgreementView(item));
        }
        return views;
    }

    public static double sumWithholdingAgreementView(WithholdingAgreementView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedThreshold + (double) parsedLimit;
    }
}
