package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.text.Text;

/** A nexus cycle. Its code is unique within a tenant. */
public final class NexusCycle {
    private final String code;
    private final String name;
    private final String currency;
    private final String entityCode;
    private final String contactEmail;
    private final int batchSize;
    private final double rate;
    private NexusCycleStatus status;

    public NexusCycle(
            String code,
            String name,
            String currency,
            String entityCode,
            String contactEmail,
            int batchSize,
            double rate,
            NexusCycleStatus status) {
        this.code = code;
        this.name = name;
        this.currency = currency;
        this.entityCode = entityCode;
        this.contactEmail = contactEmail;
        this.batchSize = batchSize;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCurrency() {
        return currency;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getRate() {
        return rate;
    }

    public NexusCycleStatus getStatus() {
        return status;
    }

    public void setStatus(NexusCycleStatus status) {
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

    public boolean canMoveTo(NexusCycleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == NexusCycleStatus.PUBLISHED;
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
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NexusCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netVolume() {
        return Math.round(((double) batchSize + rate) * 100.0) / 100.0;
    }

    public NexusCycle copy() {
        return new NexusCycle(code, name, currency, entityCode, contactEmail, batchSize, rate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
