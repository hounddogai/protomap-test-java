package com.acme.finance.regreport.validation.request;

import com.acme.finance.kit.text.Text;

/** One rolling validation mapping, with what the planners need to act on it. */
public final class RollingValidationMapping {
    private final String code;
    private final String label;
    private final int quantity;
    private final double weight;
    private final String notes;
    private RollingValidationMappingStatus status;

    public RollingValidationMapping(
            String code,
            String label,
            int quantity,
            double weight,
            String notes,
            RollingValidationMappingStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.weight = weight;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getWeight() {
        return weight;
    }

    public String getNotes() {
        return notes;
    }

    public RollingValidationMappingStatus getStatus() {
        return status;
    }

    public void setStatus(RollingValidationMappingStatus status) {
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

    public boolean canMoveTo(RollingValidationMappingStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RollingValidationMappingStatus.SUSPENDED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingValidationMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling validation mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveVolume() {
        return Math.round((weight + (double) quantity) * 100.0) / 100.0;
    }

    public RollingValidationMapping copy() {
        return new RollingValidationMapping(code, label, quantity, weight, notes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
