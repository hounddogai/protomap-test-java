package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ExposureProposalViews {
    private ExposureProposalViews() {}

    public static ExposureProposalView toExposureProposalView(ExposureProposal item) {
        return new ExposureProposalView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getRetries()),
                item.getSegment(),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ExposureProposalView> toExposureProposalViews(List<ExposureProposal> items) {
        List<ExposureProposalView> views = new ArrayList<>();
        for (ExposureProposal item : items) {
            views.add(toExposureProposalView(item));
        }
        return views;
    }

    public static double sumExposureProposalView(ExposureProposalView view) {
        int parsedRetries = Integer.parseInt(view.retriesText());
        return (double) parsedRetries;
    }
}
