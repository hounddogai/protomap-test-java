package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.text.Text;

/** A exposure override. Its code is unique within a tenant. */
public final class ExposureOverride {
    private final String code;
    private final String name;
    private final boolean active;
    private String country;
    private double discount;
    private final int quantity;
    private ExposureOverrideStatus status;

    public ExposureOverride(
            String code,
            String name,
            boolean active,
            String country,
            double discount,
            int quantity,
            ExposureOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.active = active;
        this.country = country;
        this.discount = discount;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getQuantity() {
        return quantity;
    }

    public ExposureOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureOverrideStatus status) {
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

    public boolean canMoveTo(ExposureOverrideStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ExposureOverrideStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ExposureOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double adjustedExposure() {
        return Math.round((double) quantity * discount * 100.0) / 100.0;
    }

    public ExposureOverride copy() {
        return new ExposureOverride(code, name, active, country, discount, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
