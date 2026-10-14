package com.acme.finance.revrec.contract.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ContractReservationViews {
    private ContractReservationViews() {}

    public static ContractReservationView toContractReservationView(ContractReservation item) {
        return new ContractReservationView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Integer.toString(item.getRevision()),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ContractReservationView> toContractReservationViews(List<ContractReservation> items) {
        List<ContractReservationView> views = new ArrayList<>();
        for (ContractReservation item : items) {
            views.add(toContractReservationView(item));
        }
        return views;
    }

    public static double sumContractReservationView(ContractReservationView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedRevision + parsedRatio;
    }
}
