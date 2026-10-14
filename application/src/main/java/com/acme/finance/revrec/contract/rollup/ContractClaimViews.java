package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractClaimViews {
    private ContractClaimViews() {}

    public static ContractClaimView toContractClaimView(ContractClaim item) {
        return new ContractClaimView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getNotes(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractClaimView> toContractClaimViews(List<ContractClaim> items) {
        List<ContractClaimView> views = new ArrayList<>();
        for (ContractClaim item : items) {
            views.add(toContractClaimView(item));
        }
        return views;
    }

    public static double sumContractClaimView(ContractClaimView view) {
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedCeiling + (double) parsedBookingDate;
    }
}
