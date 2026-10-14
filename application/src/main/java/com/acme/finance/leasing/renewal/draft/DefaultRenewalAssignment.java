package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.text.Text;

/** One default renewal assignment, with what the planners need to act on it. */
public final class DefaultRenewalAssignment {
    private final String code;
    private final String title;
    private final String ownerId;
    private final String country;
    private final double minimum;
    private final String timezone;
    private final String contactEmail;
    private final String notes;
    private final double cost;
    private final boolean approved;
    private final String currency;
    private DefaultRenewalAssignmentStatus status;

    public DefaultRenewalAssignment(
            String code,
            String title,
            String ownerId,
            String country,
            double minimum,
            String timezone,
            String contactEmail,
            String notes,
            double cost,
            boolean approved,
            String currency,
            DefaultRenewalAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.country = country;
        this.minimum = minimum;
        this.timezone = timezone;
        this.contactEmail = contactEmail;
        this.notes = notes;
        this.cost = cost;
        this.approved = approved;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getCountry() {
        return country;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getNotes() {
        return notes;
    }

    public double getCost() {
        return cost;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCurrency() {
        return currency;
    }

    public DefaultRenewalAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultRenewalAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultRenewalAssignmentStatus next) {
        switch (status) {
            case IDLE -> {
                return next == DefaultRenewalAssignmentStatus.WARMING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == DefaultRenewalAssignmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(DefaultRenewalAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default renewal assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "default renewal assignment", code);
    }

    public double effectiveVolume() {
        return Math.round((cost - minimum) * 100.0) / 100.0;
    }

    public DefaultRenewalAssignment copy() {
        return new DefaultRenewalAssignment(
                code,
                title,
                ownerId,
                country,
                minimum,
                timezone,
                contactEmail,
                notes,
                cost,
                approved,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
