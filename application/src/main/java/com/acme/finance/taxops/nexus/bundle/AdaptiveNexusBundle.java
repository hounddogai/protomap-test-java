package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive nexus bundle and its current status. */
public final class AdaptiveNexusBundle {
    private String code;
    private String label;
    private int version;
    private String externalRef;
    private final double discount;
    private String checksum;
    private final int tenorDays;
    private final String ownerId;
    private final int quantity;
    private final String country;
    private AdaptiveNexusBundleStatus status;

    public AdaptiveNexusBundle(
            String code,
            String label,
            int version,
            String externalRef,
            double discount,
            String checksum,
            int tenorDays,
            String ownerId,
            int quantity,
            String country,
            AdaptiveNexusBundleStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.externalRef = externalRef;
        this.discount = discount;
        this.checksum = checksum;
        this.tenorDays = tenorDays;
        this.ownerId = ownerId;
        this.quantity = quantity;
        this.country = country;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public double getDiscount() {
        return discount;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCountry() {
        return country;
    }

    public AdaptiveNexusBundleStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveNexusBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveNexusBundleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == AdaptiveNexusBundleStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == AdaptiveNexusBundleStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == AdaptiveNexusBundleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveNexusBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive nexus bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedValue() {
        return Math.round((double) tenorDays * (double) quantity * 100.0) / 100.0;
    }

    public AdaptiveNexusBundle copy() {
        return new AdaptiveNexusBundle(
                code,
                label,
                version,
                externalRef,
                discount,
                checksum,
                tenorDays,
                ownerId,
                quantity,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
