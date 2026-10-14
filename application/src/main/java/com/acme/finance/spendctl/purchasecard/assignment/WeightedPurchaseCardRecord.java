package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.text.Text;

/** The record of a weighted purchase card record and its current status. */
public final class WeightedPurchaseCardRecord {
    private final String code;
    private final String name;
    private final String category;
    private final int sequence;
    private final int valueDate;
    private final String phone;
    private final int priority;
    private final String entityCode;
    private final int capacity;
    private final double amount;
    private WeightedPurchaseCardRecordStatus status;

    public WeightedPurchaseCardRecord(
            String code,
            String name,
            String category,
            int sequence,
            int valueDate,
            String phone,
            int priority,
            String entityCode,
            int capacity,
            double amount,
            WeightedPurchaseCardRecordStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.sequence = sequence;
        this.valueDate = valueDate;
        this.phone = phone;
        this.priority = priority;
        this.entityCode = entityCode;
        this.capacity = capacity;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getSequence() {
        return sequence;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getPhone() {
        return phone;
    }

    public int getPriority() {
        return priority;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getAmount() {
        return amount;
    }

    public WeightedPurchaseCardRecordStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPurchaseCardRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedPurchaseCardRecordStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedPurchaseCardRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted purchase card record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedLoad() {
        return Math.round(((double) sequence - amount) * 100.0) / 100.0;
    }

    public WeightedPurchaseCardRecord copy() {
        return new WeightedPurchaseCardRecord(
                code,
                name,
                category,
                sequence,
                valueDate,
                phone,
                priority,
                entityCode,
                capacity,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
