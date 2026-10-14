package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.text.Text;

/** A adaptive exposure allocation. Its code is unique within a tenant. */
public final class AdaptiveExposureAllocation {
    private final String code;
    private final String name;
    private final String segment;
    private final double amount;
    private final String ownerId;
    private final double maximum;
    private final String contactEmail;
    private final String externalRef;
    private int revision;
    private AdaptiveExposureAllocationStatus status;

    public AdaptiveExposureAllocation(
            String code,
            String name,
            String segment,
            double amount,
            String ownerId,
            double maximum,
            String contactEmail,
            String externalRef,
            int revision,
            AdaptiveExposureAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.segment = segment;
        this.amount = amount;
        this.ownerId = ownerId;
        this.maximum = maximum;
        this.contactEmail = contactEmail;
        this.externalRef = externalRef;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSegment() {
        return segment;
    }

    public double getAmount() {
        return amount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public AdaptiveExposureAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveExposureAllocationStatus status) {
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

    public boolean canMoveTo(AdaptiveExposureAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == AdaptiveExposureAllocationStatus.REJECTED || next == AdaptiveExposureAllocationStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == AdaptiveExposureAllocationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveExposureAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive exposure allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveExposure() {
        return Math.round((double) revision * amount * 100.0) / 100.0;
    }

    public AdaptiveExposureAllocation copy() {
        return new AdaptiveExposureAllocation(
                code,
                name,
                segment,
                amount,
                ownerId,
                maximum,
                contactEmail,
                externalRef,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
