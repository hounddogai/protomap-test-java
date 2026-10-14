package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.text.Text;

/** A nexus schedule. Its code is unique within a tenant. */
public final class NexusSchedule {
    private final String code;
    private final String label;
    private final String timezone;
    private final double floorValue;
    private final String phone;
    private final String country;
    private NexusScheduleStatus status;

    public NexusSchedule(
            String code,
            String label,
            String timezone,
            double floorValue,
            String phone,
            String country,
            NexusScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.floorValue = floorValue;
        this.phone = phone;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getPhone() {
        return phone;
    }

    public String getCountry() {
        return country;
    }

    public NexusScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(NexusScheduleStatus status) {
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

    public boolean canMoveTo(NexusScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == NexusScheduleStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == NexusScheduleStatus.CANCELLED;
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

    public void moveTo(NexusScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return floorValue;
    }

    public NexusSchedule copy() {
        return new NexusSchedule(code, label, timezone, floorValue, phone, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
