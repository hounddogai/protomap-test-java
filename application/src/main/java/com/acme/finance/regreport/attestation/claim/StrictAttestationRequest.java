package com.acme.finance.regreport.attestation.claim;

import com.acme.finance.kit.text.Text;

/** A strict attestation request as the attestation team keeps it. */
public final class StrictAttestationRequest {
    private final String code;
    private final String label;
    private final double floorValue;
    private final String country;
    private final int valueDate;
    private final double ceiling;
    private StrictAttestationRequestStatus status;

    public StrictAttestationRequest(
            String code,
            String label,
            double floorValue,
            String country,
            int valueDate,
            double ceiling,
            StrictAttestationRequestStatus status) {
        this.code = code;
        this.label = label;
        this.floorValue = floorValue;
        this.country = country;
        this.valueDate = valueDate;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getCountry() {
        return country;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getCeiling() {
        return ceiling;
    }

    public StrictAttestationRequestStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAttestationRequestStatus status) {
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

    public boolean canMoveTo(StrictAttestationRequestStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == StrictAttestationRequestStatus.REOPENED;
            }
            case REOPENED -> {
                return next == StrictAttestationRequestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(StrictAttestationRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict attestation request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double projectedVolume() {
        return Math.round(floorValue * ceiling * 100.0) / 100.0;
    }

    public StrictAttestationRequest copy() {
        return new StrictAttestationRequest(code, label, floorValue, country, valueDate, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
