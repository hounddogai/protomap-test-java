package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.text.Text;

/** The record of a manual nexus schedule and its current status. */
public final class ManualNexusSchedule {
    private final String code;
    private final String name;
    private final int windowDays;
    private final double rate;
    private final int graceDays;
    private final double floorValue;
    private final String category;
    private final String fiscalPeriod;
    private final String unit;
    private ManualNexusScheduleStatus status;

    public ManualNexusSchedule(
            String code,
            String name,
            int windowDays,
            double rate,
            int graceDays,
            double floorValue,
            String category,
            String fiscalPeriod,
            String unit,
            ManualNexusScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.windowDays = windowDays;
        this.rate = rate;
        this.graceDays = graceDays;
        this.floorValue = floorValue;
        this.category = category;
        this.fiscalPeriod = fiscalPeriod;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getRate() {
        return rate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getCategory() {
        return category;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getUnit() {
        return unit;
    }

    public ManualNexusScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(ManualNexusScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualNexusScheduleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ManualNexusScheduleStatus.ACTIVE || next == ManualNexusScheduleStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == ManualNexusScheduleStatus.SUSPENDED || next == ManualNexusScheduleStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == ManualNexusScheduleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ManualNexusScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual nexus schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual nexus schedule", code);
    }

    public double projectedLoad() {
        return Math.round((double) graceDays * floorValue * 100.0) / 100.0;
    }

    public ManualNexusSchedule copy() {
        return new ManualNexusSchedule(
                code,
                name,
                windowDays,
                rate,
                graceDays,
                floorValue,
                category,
                fiscalPeriod,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
