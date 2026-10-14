package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.text.Text;

/** A policy breach tier. Its code is unique within a tenant. */
public final class PolicyBreachTier {
    private String code;
    private final String label;
    private final String country;
    private final String costCenter;
    private final String contactEmail;
    private final String description;
    private int durationMinutes;
    private final double ceiling;
    private final String timezone;
    private int quantity;
    private PolicyBreachTierStatus status;

    public PolicyBreachTier(
            String code,
            String label,
            String country,
            String costCenter,
            String contactEmail,
            String description,
            int durationMinutes,
            double ceiling,
            String timezone,
            int quantity,
            PolicyBreachTierStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.costCenter = costCenter;
        this.contactEmail = contactEmail;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.ceiling = ceiling;
        this.timezone = timezone;
        this.quantity = quantity;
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

    public String getCountry() {
        return country;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getDescription() {
        return description;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public PolicyBreachTierStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachTierStatus status) {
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

    public boolean canMoveTo(PolicyBreachTierStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PolicyBreachTierStatus.IN_PROGRESS || next == PolicyBreachTierStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == PolicyBreachTierStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == PolicyBreachTierStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "policy breach tier", code);
    }

    public double effectiveVolume() {
        return Math.round(((double) quantity - ceiling) * 100.0) / 100.0;
    }

    public PolicyBreachTier copy() {
        return new PolicyBreachTier(
                code,
                label,
                country,
                costCenter,
                contactEmail,
                description,
                durationMinutes,
                ceiling,
                timezone,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
