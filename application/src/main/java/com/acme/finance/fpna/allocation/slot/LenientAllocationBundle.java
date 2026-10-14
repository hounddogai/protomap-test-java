package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.text.Text;

/** The record of a lenient allocation bundle and its current status. */
public final class LenientAllocationBundle {
    private final String code;
    private final String title;
    private int endsAt;
    private final double discount;
    private final double taxRate;
    private final int updatedAt;
    private final boolean approved;
    private final int valueDate;
    private final String checksum;
    private LenientAllocationBundleStatus status;

    public LenientAllocationBundle(
            String code,
            String title,
            int endsAt,
            double discount,
            double taxRate,
            int updatedAt,
            boolean approved,
            int valueDate,
            String checksum,
            LenientAllocationBundleStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.discount = discount;
        this.taxRate = taxRate;
        this.updatedAt = updatedAt;
        this.approved = approved;
        this.valueDate = valueDate;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getDiscount() {
        return discount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getChecksum() {
        return checksum;
    }

    public LenientAllocationBundleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientAllocationBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientAllocationBundleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientAllocationBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient allocation bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "lenient allocation bundle", code);
    }

    public double effectiveLoad() {
        return Math.round((discount + (double) valueDate) * 100.0) / 100.0;
    }

    public LenientAllocationBundle copy() {
        return new LenientAllocationBundle(
                code,
                title,
                endsAt,
                discount,
                taxRate,
                updatedAt,
                approved,
                valueDate,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
