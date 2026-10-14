package com.acme.finance.revrec.deferral.allocation;

import com.acme.finance.kit.text.Text;

/** One deferral allocation, with what the planners need to act on it. */
public final class DeferralAllocation {
    private String code;
    private String title;
    private final String description;
    private final double taxRate;
    private int version;
    private int quantity;
    private int valueDate;
    private final int bookingDate;
    private final int durationMinutes;
    private final int retries;
    private final String entityCode;
    private DeferralAllocationStatus status;

    public DeferralAllocation(
            String code,
            String title,
            String description,
            double taxRate,
            int version,
            int quantity,
            int valueDate,
            int bookingDate,
            int durationMinutes,
            int retries,
            String entityCode,
            DeferralAllocationStatus status) {
        this.code = code;
        this.title = title;
        this.description = description;
        this.taxRate = taxRate;
        this.version = version;
        this.quantity = quantity;
        this.valueDate = valueDate;
        this.bookingDate = bookingDate;
        this.durationMinutes = durationMinutes;
        this.retries = retries;
        this.entityCode = entityCode;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getRetries() {
        return retries;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public DeferralAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralAllocationStatus status) {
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

    public boolean canMoveTo(DeferralAllocationStatus next) {
        switch (status) {
            case CREATED -> {
                return next == DeferralAllocationStatus.PUBLISHED;
            }
            case VALIDATED -> {
                return next == DeferralAllocationStatus.PUBLISHED;
            }
            case PUBLISHED -> {
                return next == DeferralAllocationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DeferralAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netTotal() {
        return Math.round(((double) valueDate - (double) bookingDate) * 100.0) / 100.0;
    }

    public DeferralAllocation copy() {
        return new DeferralAllocation(
                code,
                title,
                description,
                taxRate,
                version,
                quantity,
                valueDate,
                bookingDate,
                durationMinutes,
                retries,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
