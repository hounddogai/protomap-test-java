package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A collateral reservation. Its code is unique within a tenant. */
public final class CollateralReservation {
    private final String code;
    private final String name;
    private final double maximum;
    private final String description;
    private final String externalRef;
    private final List<String> tags;
    private final String label;
    private CollateralReservationStatus status;

    public CollateralReservation(
            String code,
            String name,
            double maximum,
            String description,
            String externalRef,
            List<String> tags,
            String label,
            CollateralReservationStatus status) {
        this.code = code;
        this.name = name;
        this.maximum = maximum;
        this.description = description;
        this.externalRef = externalRef;
        this.tags = tags;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getDescription() {
        return description;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getLabel() {
        return label;
    }

    public CollateralReservationStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralReservationStatus status) {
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

    public boolean canMoveTo(CollateralReservationStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CollateralReservationStatus.PENDING || next == CollateralReservationStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == CollateralReservationStatus.SUSPENDED || next == CollateralReservationStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == CollateralReservationStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CollateralReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "collateral reservation", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return maximum;
    }

    public CollateralReservation copy() {
        return new CollateralReservation(code, name, maximum, description, externalRef, tags, label, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
