package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.text.Text;

/** A global exposure entry. Its code is unique within a tenant. */
public final class GlobalExposureEntry {
    private final String code;
    private final String name;
    private final String country;
    private final int quantity;
    private final double ratio;
    private final double interestRate;
    private final boolean visible;
    private GlobalExposureEntryStatus status;

    public GlobalExposureEntry(
            String code,
            String name,
            String country,
            int quantity,
            double ratio,
            double interestRate,
            boolean visible,
            GlobalExposureEntryStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.quantity = quantity;
        this.ratio = ratio;
        this.interestRate = interestRate;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getRatio() {
        return ratio;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isVisible() {
        return visible;
    }

    public GlobalExposureEntryStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalExposureEntryStatus status) {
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

    public boolean canMoveTo(GlobalExposureEntryStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(GlobalExposureEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global exposure entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global exposure entry", code);
    }

    public double weightedExposure() {
        return Math.round(ratio * (double) quantity * 100.0) / 100.0;
    }

    public GlobalExposureEntry copy() {
        return new GlobalExposureEntry(code, name, country, quantity, ratio, interestRate, visible, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
