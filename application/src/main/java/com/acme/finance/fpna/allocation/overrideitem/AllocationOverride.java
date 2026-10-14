package com.acme.finance.fpna.allocation.overrideitem;

import com.acme.finance.kit.text.Text;

/** A allocation override. Its code is unique within a tenant. */
public final class AllocationOverride {
    private final String code;
    private String label;
    private final int attempts;
    private String region;
    private final double floorValue;
    private String contactEmail;
    private final String counterparty;
    private final String currency;
    private double exposure;
    private int endsAt;
    private AllocationOverrideStatus status;

    public AllocationOverride(
            String code,
            String label,
            int attempts,
            String region,
            double floorValue,
            String contactEmail,
            String counterparty,
            String currency,
            double exposure,
            int endsAt,
            AllocationOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.region = region;
        this.floorValue = floorValue;
        this.contactEmail = contactEmail;
        this.counterparty = counterparty;
        this.currency = currency;
        this.exposure = exposure;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCurrency() {
        return currency;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public AllocationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationOverrideStatus status) {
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

    public boolean canMoveTo(AllocationOverrideStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AllocationOverrideStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                return next == AllocationOverrideStatus.RESOLVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AllocationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netExposure() {
        return Math.round(exposure * floorValue * 100.0) / 100.0;
    }

    public AllocationOverride copy() {
        return new AllocationOverride(
                code,
                label,
                attempts,
                region,
                floorValue,
                contactEmail,
                counterparty,
                currency,
                exposure,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
