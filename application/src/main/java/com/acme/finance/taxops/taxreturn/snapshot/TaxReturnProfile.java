package com.acme.finance.taxops.taxreturn.snapshot;

import com.acme.finance.kit.text.Text;

/** A tax return profile as the tax return team keeps it. */
public final class TaxReturnProfile {
    private String code;
    private String name;
    private final double exposure;
    private String ownerId;
    private String costCenter;
    private TaxReturnProfileStatus status;

    public TaxReturnProfile(
            String code,
            String name,
            double exposure,
            String ownerId,
            String costCenter,
            TaxReturnProfileStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.ownerId = ownerId;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getExposure() {
        return exposure;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public TaxReturnProfileStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnProfileStatus status) {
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

    public boolean canMoveTo(TaxReturnProfileStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == TaxReturnProfileStatus.READY || next == TaxReturnProfileStatus.STOPPED;
            }
            case READY -> {
                return next == TaxReturnProfileStatus.DRAINING;
            }
            case DRAINING -> {
                return next == TaxReturnProfileStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return exposure;
    }

    public TaxReturnProfile copy() {
        return new TaxReturnProfile(code, name, exposure, ownerId, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
