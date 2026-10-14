package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.text.Text;

/** A tiered sweep claim as the sweep team keeps it. */
public final class TieredSweepClaim {
    private final String code;
    private final String name;
    private final double fxRate;
    private final String region;
    private final String locale;
    private final int quantity;
    private final boolean archived;
    private final String description;
    private final String contactEmail;
    private final int capacity;
    private TieredSweepClaimStatus status;

    public TieredSweepClaim(
            String code,
            String name,
            double fxRate,
            String region,
            String locale,
            int quantity,
            boolean archived,
            String description,
            String contactEmail,
            int capacity,
            TieredSweepClaimStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.region = region;
        this.locale = locale;
        this.quantity = quantity;
        this.archived = archived;
        this.description = description;
        this.contactEmail = contactEmail;
        this.capacity = capacity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getRegion() {
        return region;
    }

    public String getLocale() {
        return locale;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getDescription() {
        return description;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getCapacity() {
        return capacity;
    }

    public TieredSweepClaimStatus getStatus() {
        return status;
    }

    public void setStatus(TieredSweepClaimStatus status) {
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

    public boolean canMoveTo(TieredSweepClaimStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == TieredSweepClaimStatus.REVOKED || next == TieredSweepClaimStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredSweepClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered sweep claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveValue() {
        return Math.round((fxRate + (double) capacity) * 100.0) / 100.0;
    }

    public TieredSweepClaim copy() {
        return new TieredSweepClaim(
                code,
                name,
                fxRate,
                region,
                locale,
                quantity,
                archived,
                description,
                contactEmail,
                capacity,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
