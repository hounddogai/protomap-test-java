package com.acme.finance.leasing.remeasurement.agreement;

import com.acme.finance.kit.text.Text;

/** A remeasurement profile as the remeasurement team keeps it. */
public final class RemeasurementProfile {
    private String code;
    private String label;
    private double maximum;
    private final String country;
    private int priority;
    private final boolean active;
    private final boolean approved;
    private final String ownerId;
    private RemeasurementProfileStatus status;

    public RemeasurementProfile(
            String code,
            String label,
            double maximum,
            String country,
            int priority,
            boolean active,
            boolean approved,
            String ownerId,
            RemeasurementProfileStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.country = country;
        this.priority = priority;
        this.active = active;
        this.approved = approved;
        this.ownerId = ownerId;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getCountry() {
        return country;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public RemeasurementProfileStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementProfileStatus status) {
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

    public boolean canMoveTo(RemeasurementProfileStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RemeasurementProfileStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                return next == RemeasurementProfileStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedTotal() {
        return Math.round((maximum - (double) priority) * 100.0) / 100.0;
    }

    public RemeasurementProfile copy() {
        return new RemeasurementProfile(code, label, maximum, country, priority, active, approved, ownerId, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
