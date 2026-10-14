package com.acme.finance.credit.limitbreach.baseline;

import com.acme.finance.kit.text.Text;

/** A pending limit breach digest. Its code is unique within a tenant. */
public final class PendingLimitBreachDigest {
    private final String code;
    private final String label;
    private int revision;
    private final String category;
    private String country;
    private int capacity;
    private final int batchSize;
    private final double cost;
    private final String ledgerCode;
    private final int valueDate;
    private PendingLimitBreachDigestStatus status;

    public PendingLimitBreachDigest(
            String code,
            String label,
            int revision,
            String category,
            String country,
            int capacity,
            int batchSize,
            double cost,
            String ledgerCode,
            int valueDate,
            PendingLimitBreachDigestStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.category = category;
        this.country = country;
        this.capacity = capacity;
        this.batchSize = batchSize;
        this.cost = cost;
        this.ledgerCode = ledgerCode;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCategory() {
        return category;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getCost() {
        return cost;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getValueDate() {
        return valueDate;
    }

    public PendingLimitBreachDigestStatus getStatus() {
        return status;
    }

    public void setStatus(PendingLimitBreachDigestStatus status) {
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

    public boolean canMoveTo(PendingLimitBreachDigestStatus next) {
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
                return next == PendingLimitBreachDigestStatus.REJECTED || next == PendingLimitBreachDigestStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == PendingLimitBreachDigestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PendingLimitBreachDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending limit breach digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedVolume() {
        return Math.round(((double) capacity - (double) revision) * 100.0) / 100.0;
    }

    public PendingLimitBreachDigest copy() {
        return new PendingLimitBreachDigest(
                code,
                label,
                revision,
                category,
                country,
                capacity,
                batchSize,
                cost,
                ledgerCode,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
