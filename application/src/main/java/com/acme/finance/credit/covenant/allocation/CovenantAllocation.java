package com.acme.finance.credit.covenant.allocation;

import com.acme.finance.kit.text.Text;

/** One covenant allocation, with what the planners need to act on it. */
public final class CovenantAllocation {
    private final String code;
    private final String label;
    private final double threshold;
    private final int limit;
    private final String region;
    private final String externalRef;
    private final double cost;
    private final String entityCode;
    private final int quantity;
    private final String phone;
    private int version;
    private CovenantAllocationStatus status;

    public CovenantAllocation(
            String code,
            String label,
            double threshold,
            int limit,
            String region,
            String externalRef,
            double cost,
            String entityCode,
            int quantity,
            String phone,
            int version,
            CovenantAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.threshold = threshold;
        this.limit = limit;
        this.region = region;
        this.externalRef = externalRef;
        this.cost = cost;
        this.entityCode = entityCode;
        this.quantity = quantity;
        this.phone = phone;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getLimit() {
        return limit;
    }

    public String getRegion() {
        return region;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getCost() {
        return cost;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getPhone() {
        return phone;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public CovenantAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantAllocationStatus status) {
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

    public boolean canMoveTo(CovenantAllocationStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == CovenantAllocationStatus.REVOKED || next == CovenantAllocationStatus.EXPIRED;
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

    public void moveTo(CovenantAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "covenant allocation", code);
    }

    public double netTotal() {
        return Math.round((threshold + (double) quantity) * 100.0) / 100.0;
    }

    public CovenantAllocation copy() {
        return new CovenantAllocation(
                code,
                label,
                threshold,
                limit,
                region,
                externalRef,
                cost,
                entityCode,
                quantity,
                phone,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
