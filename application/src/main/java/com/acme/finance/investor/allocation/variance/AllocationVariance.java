package com.acme.finance.investor.allocation.variance;

import com.acme.finance.kit.text.Text;

/** A allocation variance as the allocation team keeps it. */
public final class AllocationVariance {
    private final String code;
    private String title;
    private final String ownerId;
    private double floorValue;
    private String glAccount;
    private int batchSize;
    private final String phone;
    private AllocationVarianceStatus status;

    public AllocationVariance(
            String code,
            String title,
            String ownerId,
            double floorValue,
            String glAccount,
            int batchSize,
            String phone,
            AllocationVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.floorValue = floorValue;
        this.glAccount = glAccount;
        this.batchSize = batchSize;
        this.phone = phone;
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

    public String getOwnerId() {
        return ownerId;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getPhone() {
        return phone;
    }

    public AllocationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationVarianceStatus status) {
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

    public boolean canMoveTo(AllocationVarianceStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == AllocationVarianceStatus.REJECTED || next == AllocationVarianceStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == AllocationVarianceStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AllocationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) batchSize - floorValue) * 100.0) / 100.0;
    }

    public AllocationVariance copy() {
        return new AllocationVariance(code, title, ownerId, floorValue, glAccount, batchSize, phone, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
