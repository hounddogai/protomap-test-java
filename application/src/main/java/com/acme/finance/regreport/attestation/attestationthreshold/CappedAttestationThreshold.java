package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.text.Text;

/** One capped attestation threshold, with what the planners need to act on it. */
public final class CappedAttestationThreshold {
    private final String code;
    private final String title;
    private final int quantity;
    private final String notes;
    private final double floorValue;
    private final String ownerId;
    private final boolean pinned;
    private int version;
    private final String region;
    private final String externalRef;
    private final String name;
    private CappedAttestationThresholdStatus status;

    public CappedAttestationThreshold(
            String code,
            String title,
            int quantity,
            String notes,
            double floorValue,
            String ownerId,
            boolean pinned,
            int version,
            String region,
            String externalRef,
            String name,
            CappedAttestationThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.notes = notes;
        this.floorValue = floorValue;
        this.ownerId = ownerId;
        this.pinned = pinned;
        this.version = version;
        this.region = region;
        this.externalRef = externalRef;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getNotes() {
        return notes;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getRegion() {
        return region;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getName() {
        return name;
    }

    public CappedAttestationThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(CappedAttestationThresholdStatus status) {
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

    public boolean canMoveTo(CappedAttestationThresholdStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CappedAttestationThresholdStatus.REOPENED;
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
                return next == CappedAttestationThresholdStatus.REOPENED;
            }
            case REOPENED -> {
                return next == CappedAttestationThresholdStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CappedAttestationThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped attestation threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedTotal() {
        return Math.round((floorValue + (double) quantity) * 100.0) / 100.0;
    }

    public CappedAttestationThreshold copy() {
        return new CappedAttestationThreshold(
                code,
                title,
                quantity,
                notes,
                floorValue,
                ownerId,
                pinned,
                version,
                region,
                externalRef,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
