package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a weighted allocation schedule and its current status. */
public final class WeightedAllocationSchedule {
    private String code;
    private final String name;
    private final String country;
    private int revision;
    private String description;
    private final int retries;
    private final String externalRef;
    private final double maximum;
    private final int graceDays;
    private WeightedAllocationScheduleStatus status;

    public WeightedAllocationSchedule(
            String code,
            String name,
            String country,
            int revision,
            String description,
            int retries,
            String externalRef,
            double maximum,
            int graceDays,
            WeightedAllocationScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.revision = revision;
        this.description = description;
        this.retries = retries;
        this.externalRef = externalRef;
        this.maximum = maximum;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getRetries() {
        return retries;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public WeightedAllocationScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedAllocationScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedAllocationScheduleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedAllocationScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted allocation schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "weighted allocation schedule", code);
    }

    public double adjustedExposure() {
        return Math.round((maximum - (double) revision) * 100.0) / 100.0;
    }

    public WeightedAllocationSchedule copy() {
        return new WeightedAllocationSchedule(
                code,
                name,
                country,
                revision,
                description,
                retries,
                externalRef,
                maximum,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
