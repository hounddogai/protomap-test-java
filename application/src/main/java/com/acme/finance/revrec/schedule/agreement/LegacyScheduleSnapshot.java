package com.acme.finance.revrec.schedule.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a legacy schedule snapshot and its current status. */
public final class LegacyScheduleSnapshot {
    private final String code;
    private final String title;
    private final String notes;
    private final String summary;
    private final boolean active;
    private final double floorValue;
    private final double cost;
    private final double budget;
    private final String checksum;
    private final String country;
    private LegacyScheduleSnapshotStatus status;

    public LegacyScheduleSnapshot(
            String code,
            String title,
            String notes,
            String summary,
            boolean active,
            double floorValue,
            double cost,
            double budget,
            String checksum,
            String country,
            LegacyScheduleSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.notes = notes;
        this.summary = summary;
        this.active = active;
        this.floorValue = floorValue;
        this.cost = cost;
        this.budget = budget;
        this.checksum = checksum;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getNotes() {
        return notes;
    }

    public String getSummary() {
        return summary;
    }

    public boolean isActive() {
        return active;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getCost() {
        return cost;
    }

    public double getBudget() {
        return budget;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getCountry() {
        return country;
    }

    public LegacyScheduleSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyScheduleSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyScheduleSnapshotStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == LegacyScheduleSnapshotStatus.DONE || next == LegacyScheduleSnapshotStatus.FAILED;
            }
            case DONE -> {
                return next == LegacyScheduleSnapshotStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LegacyScheduleSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy schedule snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "legacy schedule snapshot", code);
    }

    public double adjustedVolume() {
        return Math.round((budget + cost) * 100.0) / 100.0;
    }

    public LegacyScheduleSnapshot copy() {
        return new LegacyScheduleSnapshot(
                code,
                title,
                notes,
                summary,
                active,
                floorValue,
                cost,
                budget,
                checksum,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
