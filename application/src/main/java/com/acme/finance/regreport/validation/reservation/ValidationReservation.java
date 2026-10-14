package com.acme.finance.regreport.validation.reservation;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A validation reservation as the validation team keeps it. */
public final class ValidationReservation {
    private final String code;
    private final String name;
    private final double floorValue;
    private final int batchSize;
    private final double threshold;
    private final String country;
    private final List<String> tags;
    private final String notes;
    private final double maximum;
    private final String locale;
    private ValidationReservationStatus status;

    public ValidationReservation(
            String code,
            String name,
            double floorValue,
            int batchSize,
            double threshold,
            String country,
            List<String> tags,
            String notes,
            double maximum,
            String locale,
            ValidationReservationStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.batchSize = batchSize;
        this.threshold = threshold;
        this.country = country;
        this.tags = tags;
        this.notes = notes;
        this.maximum = maximum;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getCountry() {
        return country;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getNotes() {
        return notes;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getLocale() {
        return locale;
    }

    public ValidationReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationReservationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ValidationReservationStatus.REJECTED || next == ValidationReservationStatus.WITHDRAWN;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ValidationReservationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ValidationReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "validation reservation", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round(threshold * maximum * 100.0) / 100.0;
    }

    public ValidationReservation copy() {
        return new ValidationReservation(
                code,
                name,
                floorValue,
                batchSize,
                threshold,
                country,
                tags,
                notes,
                maximum,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
