package com.acme.finance.spendctl.vendorspend.ledger;

import com.acme.finance.kit.text.Text;

/** One vendor spend allocation, with what the planners need to act on it. */
public final class VendorSpendAllocation {
    private String code;
    private final String label;
    private final double principal;
    private int expiresAt;
    private final String reviewer;
    private final String segment;
    private final String checksum;
    private final boolean approved;
    private final double floorValue;
    private VendorSpendAllocationStatus status;

    public VendorSpendAllocation(
            String code,
            String label,
            double principal,
            int expiresAt,
            String reviewer,
            String segment,
            String checksum,
            boolean approved,
            double floorValue,
            VendorSpendAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.principal = principal;
        this.expiresAt = expiresAt;
        this.reviewer = reviewer;
        this.segment = segment;
        this.checksum = checksum;
        this.approved = approved;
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

    public double getPrincipal() {
        return principal;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getSegment() {
        return segment;
    }

    public String getChecksum() {
        return checksum;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public VendorSpendAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendAllocationStatus status) {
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

    public boolean canMoveTo(VendorSpendAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == VendorSpendAllocationStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedValue() {
        return Math.round(((double) expiresAt - principal) * 100.0) / 100.0;
    }

    public VendorSpendAllocation copy() {
        return new VendorSpendAllocation(
                code,
                label,
                principal,
                expiresAt,
                reviewer,
                segment,
                checksum,
                approved,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
