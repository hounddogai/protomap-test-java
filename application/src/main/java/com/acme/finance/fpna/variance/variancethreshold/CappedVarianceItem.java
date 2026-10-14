package com.acme.finance.fpna.variance.variancethreshold;

import com.acme.finance.kit.text.Text;

/** One capped variance item, with what the planners need to act on it. */
public final class CappedVarianceItem {
    private String code;
    private String name;
    private String invoiceRef;
    private final String country;
    private int version;
    private int attempts;
    private final double interestRate;
    private final int capacity;
    private final double floorValue;
    private final String contactEmail;
    private CappedVarianceItemStatus status;

    public CappedVarianceItem(
            String code,
            String name,
            String invoiceRef,
            String country,
            int version,
            int attempts,
            double interestRate,
            int capacity,
            double floorValue,
            String contactEmail,
            CappedVarianceItemStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.country = country;
        this.version = version;
        this.attempts = attempts;
        this.interestRate = interestRate;
        this.capacity = capacity;
        this.floorValue = floorValue;
        this.contactEmail = contactEmail;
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

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getCountry() {
        return country;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public CappedVarianceItemStatus getStatus() {
        return status;
    }

    public void setStatus(CappedVarianceItemStatus status) {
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

    public boolean canMoveTo(CappedVarianceItemStatus next) {
        switch (status) {
            case CREATED -> {
                return next == CappedVarianceItemStatus.PUBLISHED || next == CappedVarianceItemStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == CappedVarianceItemStatus.PUBLISHED || next == CappedVarianceItemStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == CappedVarianceItemStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedVarianceItemStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped variance item %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "capped variance item", code);
    }

    public double projectedVolume() {
        return Math.round(((double) attempts + (double) version) * 100.0) / 100.0;
    }

    public CappedVarianceItem copy() {
        return new CappedVarianceItem(
                code,
                name,
                invoiceRef,
                country,
                version,
                attempts,
                interestRate,
                capacity,
                floorValue,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
