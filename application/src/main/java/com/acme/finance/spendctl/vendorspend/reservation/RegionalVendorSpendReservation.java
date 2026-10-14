package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.text.Text;

/** One regional vendor spend reservation, with what the planners need to act on it. */
public final class RegionalVendorSpendReservation {
    private final String code;
    private final String name;
    private final double weight;
    private final int valueDate;
    private final String invoiceRef;
    private final int batchSize;
    private final String region;
    private final String summary;
    private int createdAt;
    private final double amount;
    private RegionalVendorSpendReservationStatus status;

    public RegionalVendorSpendReservation(
            String code,
            String name,
            double weight,
            int valueDate,
            String invoiceRef,
            int batchSize,
            String region,
            String summary,
            int createdAt,
            double amount,
            RegionalVendorSpendReservationStatus status) {
        this.code = code;
        this.name = name;
        this.weight = weight;
        this.valueDate = valueDate;
        this.invoiceRef = invoiceRef;
        this.batchSize = batchSize;
        this.region = region;
        this.summary = summary;
        this.createdAt = createdAt;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getWeight() {
        return weight;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getRegion() {
        return region;
    }

    public String getSummary() {
        return summary;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getAmount() {
        return amount;
    }

    public RegionalVendorSpendReservationStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalVendorSpendReservationStatus status) {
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

    public boolean canMoveTo(RegionalVendorSpendReservationStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == RegionalVendorSpendReservationStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalVendorSpendReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional vendor spend reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "regional vendor spend reservation", code);
    }

    public double projectedValue() {
        return Math.round(((double) createdAt + (double) batchSize) * 100.0) / 100.0;
    }

    public RegionalVendorSpendReservation copy() {
        return new RegionalVendorSpendReservation(
                code,
                name,
                weight,
                valueDate,
                invoiceRef,
                batchSize,
                region,
                summary,
                createdAt,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
