package com.acme.finance.credit.rating.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RatingAgreementViews {
    private RatingAgreementViews() {}

    public static RatingAgreementView toRatingAgreementView(RatingAgreement item) {
        return new RatingAgreementView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RatingAgreementView> toRatingAgreementViews(List<RatingAgreement> items) {
        List<RatingAgreementView> views = new ArrayList<>();
        for (RatingAgreement item : items) {
            views.add(toRatingAgreementView(item));
        }
        return views;
    }

    public static double sumRatingAgreementView(RatingAgreementView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedCost = Double.parseDouble(view.cost());
        return parsedApprovalLimit + parsedCost;
    }
}
