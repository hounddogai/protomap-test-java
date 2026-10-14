package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A seasonal filing reservation as the filing team keeps it. */
public final class SeasonalFilingReservation {
    private final String code;
    private final String label;
    private final String summary;
    private final String segment;
    private final String entityCode;
    private final int capacity;
    private final double discount;
    private final int quantity;
    private final String counterparty;
    private final Map<String, String> attributes;
    private SeasonalFilingReservationStatus status;

    public SeasonalFilingReservation(
            String code,
            String label,
            String summary,
            String segment,
            String entityCode,
            int capacity,
            double discount,
            int quantity,
            String counterparty,
            Map<String, String> attributes,
            SeasonalFilingReservationStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.segment = segment;
        this.entityCode = entityCode;
        this.capacity = capacity;
        this.discount = discount;
        this.quantity = quantity;
        this.counterparty = counterparty;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSummary() {
        return summary;
    }

    public String getSegment() {
        return segment;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getDiscount() {
        return discount;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public SeasonalFilingReservationStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalFilingReservationStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalFilingReservationStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalFilingReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal filing reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "seasonal filing reservation", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netTotal() {
        return Math.round((double) quantity * (double) capacity * 100.0) / 100.0;
    }

    public SeasonalFilingReservation copy() {
        return new SeasonalFilingReservation(
                code,
                label,
                summary,
                segment,
                entityCode,
                capacity,
                discount,
                quantity,
                counterparty,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
