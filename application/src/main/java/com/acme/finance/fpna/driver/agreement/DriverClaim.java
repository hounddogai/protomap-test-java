package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a driver claim and its current status. */
public final class DriverClaim {
    private final String code;
    private final String title;
    private final String externalRef;
    private final double floorValue;
    private final int quantity;
    private final int retries;
    private DriverClaimStatus status;

    public DriverClaim(
            String code,
            String title,
            String externalRef,
            double floorValue,
            int quantity,
            int retries,
            DriverClaimStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.floorValue = floorValue;
        this.quantity = quantity;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getRetries() {
        return retries;
    }

    public DriverClaimStatus getStatus() {
        return status;
    }

    public void setStatus(DriverClaimStatus status) {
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

    public boolean canMoveTo(DriverClaimStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == DriverClaimStatus.COMPLETED || next == DriverClaimStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == DriverClaimStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DriverClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedVolume() {
        return Math.round(((double) quantity + floorValue) * 100.0) / 100.0;
    }

    public DriverClaim copy() {
        return new DriverClaim(code, title, externalRef, floorValue, quantity, retries, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
