package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a limit breach estimate and its current status. */
public final class LimitBreachEstimate {
    private final String code;
    private final String name;
    private final double discount;
    private final String invoiceRef;
    private final String unit;
    private final int sequence;
    private final String fiscalPeriod;
    private final Map<String, String> attributes;
    private final String ownerId;
    private final double amount;
    private final double weight;
    private LimitBreachEstimateStatus status;

    public LimitBreachEstimate(
            String code,
            String name,
            double discount,
            String invoiceRef,
            String unit,
            int sequence,
            String fiscalPeriod,
            Map<String, String> attributes,
            String ownerId,
            double amount,
            double weight,
            LimitBreachEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.invoiceRef = invoiceRef;
        this.unit = unit;
        this.sequence = sequence;
        this.fiscalPeriod = fiscalPeriod;
        this.attributes = attributes;
        this.ownerId = ownerId;
        this.amount = amount;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getUnit() {
        return unit;
    }

    public int getSequence() {
        return sequence;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getAmount() {
        return amount;
    }

    public double getWeight() {
        return weight;
    }

    public LimitBreachEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachEstimateStatus status) {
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

    public boolean canMoveTo(LimitBreachEstimateStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LimitBreachEstimateStatus.PENDING;
            }
            case PENDING -> {
                return next == LimitBreachEstimateStatus.ACTIVE;
            }
            case ACTIVE -> {
                return next == LimitBreachEstimateStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == LimitBreachEstimateStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "limit breach estimate", code);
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

    public double projectedVolume() {
        return Math.round((discount - amount) * 100.0) / 100.0;
    }

    public LimitBreachEstimate copy() {
        return new LimitBreachEstimate(
                code,
                name,
                discount,
                invoiceRef,
                unit,
                sequence,
                fiscalPeriod,
                attributes,
                ownerId,
                amount,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
