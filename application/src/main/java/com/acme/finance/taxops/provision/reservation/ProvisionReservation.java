package com.acme.finance.taxops.provision.reservation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a provision reservation and its current status. */
public final class ProvisionReservation {
    private String code;
    private final String label;
    private final int windowDays;
    private final double budget;
    private String phone;
    private String notes;
    private final String costCenter;
    private final int limit;
    private final Map<String, String> attributes;
    private ProvisionReservationStatus status;

    public ProvisionReservation(
            String code,
            String label,
            int windowDays,
            double budget,
            String phone,
            String notes,
            String costCenter,
            int limit,
            Map<String, String> attributes,
            ProvisionReservationStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.budget = budget;
        this.phone = phone;
        this.notes = notes;
        this.costCenter = costCenter;
        this.limit = limit;
        this.attributes = attributes;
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

    public int getWindowDays() {
        return windowDays;
    }

    public double getBudget() {
        return budget;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getLimit() {
        return limit;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public ProvisionReservationStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionReservationStatus status) {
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

    public boolean canMoveTo(ProvisionReservationStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ProvisionReservationStatus.REVOKED || next == ProvisionReservationStatus.EXPIRED;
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
                return next == ProvisionReservationStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ProvisionReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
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

    public double adjustedExposure() {
        return Math.round((budget - (double) windowDays) * 100.0) / 100.0;
    }

    public ProvisionReservation copy() {
        return new ProvisionReservation(
                code,
                label,
                windowDays,
                budget,
                phone,
                notes,
                costCenter,
                limit,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
