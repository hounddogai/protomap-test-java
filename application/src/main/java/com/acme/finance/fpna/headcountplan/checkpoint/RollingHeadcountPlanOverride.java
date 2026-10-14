package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.text.Text;

/** A rolling headcount plan override as the headcount plan team keeps it. */
public final class RollingHeadcountPlanOverride {
    private final String code;
    private String title;
    private final double maximum;
    private final double floorValue;
    private int version;
    private final boolean visible;
    private String ownerId;
    private final int capacity;
    private String invoiceRef;
    private RollingHeadcountPlanOverrideStatus status;

    public RollingHeadcountPlanOverride(
            String code,
            String title,
            double maximum,
            double floorValue,
            int version,
            boolean visible,
            String ownerId,
            int capacity,
            String invoiceRef,
            RollingHeadcountPlanOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.floorValue = floorValue;
        this.version = version;
        this.visible = visible;
        this.ownerId = ownerId;
        this.capacity = capacity;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public RollingHeadcountPlanOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(RollingHeadcountPlanOverrideStatus status) {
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

    public boolean canMoveTo(RollingHeadcountPlanOverrideStatus next) {
        switch (status) {
            case OPEN -> {
                return next == RollingHeadcountPlanOverrideStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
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

    public void moveTo(RollingHeadcountPlanOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling headcount plan override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "rolling headcount plan override", code);
    }

    public double effectiveLoad() {
        return Math.round(((double) capacity + floorValue) * 100.0) / 100.0;
    }

    public RollingHeadcountPlanOverride copy() {
        return new RollingHeadcountPlanOverride(
                code,
                title,
                maximum,
                floorValue,
                version,
                visible,
                ownerId,
                capacity,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
