package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundAgreementViews {
    private FundAgreementViews() {}

    public static FundAgreementView toFundAgreementView(FundAgreement item) {
        return new FundAgreementView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundAgreementView> toFundAgreementViews(List<FundAgreement> items) {
        List<FundAgreementView> views = new ArrayList<>();
        for (FundAgreement item : items) {
            views.add(toFundAgreementView(item));
        }
        return views;
    }

    public static double sumFundAgreementView(FundAgreementView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedVersion = Integer.parseInt(view.version());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedInterestRate + (double) parsedVersion + (double) parsedSequence;
    }
}
