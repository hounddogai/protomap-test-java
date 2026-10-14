package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NexusScheduleViews {
    private NexusScheduleViews() {}

    public static NexusScheduleView toNexusScheduleView(NexusSchedule item) {
        return new NexusScheduleView(
                item.getCode(),
                item.getLabel(),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getPhone(), 80),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NexusScheduleView> toNexusScheduleViews(List<NexusSchedule> items) {
        List<NexusScheduleView> views = new ArrayList<>();
        for (NexusSchedule item : items) {
            views.add(toNexusScheduleView(item));
        }
        return views;
    }

    public static double sumNexusScheduleView(NexusScheduleView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        return parsedFloorValue;
    }
}
