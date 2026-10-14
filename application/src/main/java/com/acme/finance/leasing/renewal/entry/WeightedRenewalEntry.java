package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.text.Text;

/** The record of a weighted renewal entry and its current status. */
public final class WeightedRenewalEntry {
    private String code;
    private final String title;
    private String checksum;
    private final String costCenter;
    private final double approvalLimit;
    private final double discount;
    private final int capacity;
    private final double fxRate;
    private final boolean approved;
    private WeightedRenewalEntryStatus status;

    public WeightedRenewalEntry(
            String code,
            String title,
            String checksum,
            String costCenter,
            double approvalLimit,
            double discount,
            int capacity,
            double fxRate,
            boolean approved,
            WeightedRenewalEntryStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.costCenter = costCenter;
        this.approvalLimit = approvalLimit;
        this.discount = discount;
        this.capacity = capacity;
        this.fxRate = fxRate;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getDiscount() {
        return discount;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getFxRate() {
        return fxRate;
    }

    public boolean isApproved() {
        return approved;
    }

    public WeightedRenewalEntryStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedRenewalEntryStatus status) {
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

    public boolean canMoveTo(WeightedRenewalEntryStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == WeightedRenewalEntryStatus.REJECTED;
            }
            case APPROVED -> {
                return next == WeightedRenewalEntryStatus.REJECTED || next == WeightedRenewalEntryStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == WeightedRenewalEntryStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(WeightedRenewalEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted renewal entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedTotal() {
        return Math.round((fxRate - approvalLimit) * 100.0) / 100.0;
    }

    public WeightedRenewalEntry copy() {
        return new WeightedRenewalEntry(
                code,
                title,
                checksum,
                costCenter,
                approvalLimit,
                discount,
                capacity,
                fxRate,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
