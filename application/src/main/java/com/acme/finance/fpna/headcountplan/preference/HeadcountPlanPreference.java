package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.text.Text;

/** One headcount plan preference, with what the planners need to act on it. */
public final class HeadcountPlanPreference {
    private final String code;
    private final String label;
    private final int graceDays;
    private final double ceiling;
    private final String unit;
    private final double weight;
    private int startsAt;
    private final String checksum;
    private final double minimum;
    private HeadcountPlanPreferenceStatus status;

    public HeadcountPlanPreference(
            String code,
            String label,
            int graceDays,
            double ceiling,
            String unit,
            double weight,
            int startsAt,
            String checksum,
            double minimum,
            HeadcountPlanPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.graceDays = graceDays;
        this.ceiling = ceiling;
        this.unit = unit;
        this.weight = weight;
        this.startsAt = startsAt;
        this.checksum = checksum;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getUnit() {
        return unit;
    }

    public double getWeight() {
        return weight;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getMinimum() {
        return minimum;
    }

    public HeadcountPlanPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanPreferenceStatus status) {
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

    public boolean canMoveTo(HeadcountPlanPreferenceStatus next) {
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
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == HeadcountPlanPreferenceStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedTotal() {
        return Math.round(weight * minimum * 100.0) / 100.0;
    }

    public HeadcountPlanPreference copy() {
        return new HeadcountPlanPreference(
                code,
                label,
                graceDays,
                ceiling,
                unit,
                weight,
                startsAt,
                checksum,
                minimum,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
