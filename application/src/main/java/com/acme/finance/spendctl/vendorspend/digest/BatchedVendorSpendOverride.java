package com.acme.finance.spendctl.vendorspend.digest;

import com.acme.finance.kit.text.Text;

/** The record of a batched vendor spend override and its current status. */
public final class BatchedVendorSpendOverride {
    private final String code;
    private String name;
    private String category;
    private int quantity;
    private final String phone;
    private int limit;
    private final String contactEmail;
    private final String reviewer;
    private final double interestRate;
    private BatchedVendorSpendOverrideStatus status;

    public BatchedVendorSpendOverride(
            String code,
            String name,
            String category,
            int quantity,
            String phone,
            int limit,
            String contactEmail,
            String reviewer,
            double interestRate,
            BatchedVendorSpendOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.quantity = quantity;
        this.phone = phone;
        this.limit = limit;
        this.contactEmail = contactEmail;
        this.reviewer = reviewer;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getPhone() {
        return phone;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public BatchedVendorSpendOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedVendorSpendOverrideStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedVendorSpendOverrideStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BatchedVendorSpendOverrideStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedVendorSpendOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched vendor spend override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "batched vendor spend override", code);
    }

    public double effectiveExposure() {
        return Math.round(((double) quantity + (double) limit) * 100.0) / 100.0;
    }

    public BatchedVendorSpendOverride copy() {
        return new BatchedVendorSpendOverride(
                code,
                name,
                category,
                quantity,
                phone,
                limit,
                contactEmail,
                reviewer,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
