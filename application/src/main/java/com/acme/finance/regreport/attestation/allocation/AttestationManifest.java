package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.text.Text;

/** A attestation manifest. Its code is unique within a tenant. */
public final class AttestationManifest {
    private String code;
    private String label;
    private String timezone;
    private final String unit;
    private final String contactEmail;
    private final double taxRate;
    private final double floorValue;
    private AttestationManifestStatus status;

    public AttestationManifest(
            String code,
            String label,
            String timezone,
            String unit,
            String contactEmail,
            double taxRate,
            double floorValue,
            AttestationManifestStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.unit = unit;
        this.contactEmail = contactEmail;
        this.taxRate = taxRate;
        this.floorValue = floorValue;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public String getUnit() {
        return unit;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public AttestationManifestStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationManifestStatus status) {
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

    public boolean canMoveTo(AttestationManifestStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == AttestationManifestStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == AttestationManifestStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(AttestationManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "attestation manifest", code);
    }

    public double projectedTotal() {
        return Math.round((taxRate - floorValue) * 100.0) / 100.0;
    }

    public AttestationManifest copy() {
        return new AttestationManifest(code, label, timezone, unit, contactEmail, taxRate, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
