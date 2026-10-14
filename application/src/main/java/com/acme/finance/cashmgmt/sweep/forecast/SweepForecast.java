package com.acme.finance.cashmgmt.sweep.forecast;

import com.acme.finance.kit.text.Text;

/** The record of a sweep forecast and its current status. */
public final class SweepForecast {
    private final String code;
    private final String title;
    private final String costCenter;
    private final boolean active;
    private final boolean archived;
    private final String phone;
    private final int sequence;
    private final double cost;
    private final double ratio;
    private SweepForecastStatus status;

    public SweepForecast(
            String code,
            String title,
            String costCenter,
            boolean active,
            boolean archived,
            String phone,
            int sequence,
            double cost,
            double ratio,
            SweepForecastStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.active = active;
        this.archived = archived;
        this.phone = phone;
        this.sequence = sequence;
        this.cost = cost;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getPhone() {
        return phone;
    }

    public int getSequence() {
        return sequence;
    }

    public double getCost() {
        return cost;
    }

    public double getRatio() {
        return ratio;
    }

    public SweepForecastStatus getStatus() {
        return status;
    }

    public void setStatus(SweepForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SweepForecastStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == SweepForecastStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == SweepForecastStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == SweepForecastStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SweepForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "sweep forecast", code);
    }

    public double adjustedValue() {
        return Math.round((ratio + (double) sequence) * 100.0) / 100.0;
    }

    public SweepForecast copy() {
        return new SweepForecast(code, title, costCenter, active, archived, phone, sequence, cost, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
