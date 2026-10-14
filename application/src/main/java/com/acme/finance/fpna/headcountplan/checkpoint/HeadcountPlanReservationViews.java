package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanReservationViews {
    private HeadcountPlanReservationViews() {}

    public static HeadcountPlanReservationView toHeadcountPlanReservationView(HeadcountPlanReservation item) {
        return new HeadcountPlanReservationView(
                item.getCode(),
                item.getLabel(),
                item.getFiscalPeriod(),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getCountry(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<HeadcountPlanReservationView> toHeadcountPlanReservationViews(List<HeadcountPlanReservation> items) {
        List<HeadcountPlanReservationView> views = new ArrayList<>();
        for (HeadcountPlanReservation item : items) {
            views.add(toHeadcountPlanReservationView(item));
        }
        return views;
    }

    public static double sumHeadcountPlanReservationView(HeadcountPlanReservationView view) {
        int parsedLimit = Integer.parseInt(view.limitText());
        return (double) parsedLimit;
    }
}
