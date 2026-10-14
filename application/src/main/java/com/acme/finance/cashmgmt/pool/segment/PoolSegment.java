package com.acme.finance.cashmgmt.pool.segment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A pool segment. Its code is unique within a tenant. */
public final class PoolSegment {
    private final String code;
    private final String name;
    private final boolean approved;
    private final String invoiceRef;
    private final boolean archived;
    private final String ledgerCode;
    private final String currency;
    private final int valueDate;
    private final double weight;
    private final Map<String, String> attributes;
    private PoolSegmentStatus status;

    public PoolSegment(
            String code,
            String name,
            boolean approved,
            String invoiceRef,
            boolean archived,
            String ledgerCode,
            String currency,
            int valueDate,
            double weight,
            Map<String, String> attributes,
            PoolSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.invoiceRef = invoiceRef;
        this.archived = archived;
        this.ledgerCode = ledgerCode;
        this.currency = currency;
        this.valueDate = valueDate;
        this.weight = weight;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCurrency() {
        return currency;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getWeight() {
        return weight;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public PoolSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(PoolSegmentStatus status) {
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

    public boolean canMoveTo(PoolSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == PoolSegmentStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                return next == PoolSegmentStatus.COMPLETED;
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

    public void moveTo(PoolSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pool segment", code);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double effectiveLoad() {
        return Math.round((weight - (double) valueDate) * 100.0) / 100.0;
    }

    public PoolSegment copy() {
        return new PoolSegment(
                code,
                name,
                approved,
                invoiceRef,
                archived,
                ledgerCode,
                currency,
                valueDate,
                weight,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
